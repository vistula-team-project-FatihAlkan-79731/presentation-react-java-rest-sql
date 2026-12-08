import { describe, expect, it, vi, beforeEach } from 'vitest'
import { render, screen } from '@testing-library/react'
import userEvent from '@testing-library/user-event'
import { MemoryRouter, Route, Routes } from 'react-router-dom'
import BookFormPage, { validate } from '../pages/BookFormPage.jsx'
import * as api from '../api/client.js'

vi.mock('../api/client.js', async (original) => ({
  ...(await original()),
  getCategories: vi.fn(),
  createBook: vi.fn()
}))

function renderForm() {
  return render(
    <MemoryRouter initialEntries={['/books/new']}>
      <Routes>
        <Route path="/books/new" element={<BookFormPage />} />
        <Route path="/books/:id" element={<p>Details page</p>} />
      </Routes>
    </MemoryRouter>
  )
}

describe('BookFormPage', () => {
  beforeEach(() => {
    api.getCategories.mockResolvedValue([{ id: 2, name: 'Science Fiction', bookCount: 4 }])
    api.createBook.mockReset()
  })

  it('validate() finds the missing fields', () => {
    const errors = validate({ title: ' ', author: '', publicationYear: 3000, pages: '-1', categoryId: '' })
    expect(Object.keys(errors)).toEqual(['title', 'author', 'publicationYear', 'pages', 'categoryId'])
  })

  it('shows errors and does not call the API for an empty form', async () => {
    renderForm()
    await userEvent.click(screen.getByRole('button', { name: 'Save' }))
    expect(screen.getByText('Title is required')).toBeInTheDocument()
    expect(api.createBook).not.toHaveBeenCalled()
  })

  it('sends the book and opens the details page', async () => {
    api.createBook.mockResolvedValue({ id: 14 })
    renderForm()
    await screen.findByRole('option', { name: 'Science Fiction' })
    await userEvent.type(screen.getByLabelText('Title'), 'Foundation')
    await userEvent.type(screen.getByLabelText('Author'), 'Isaac Asimov')
    await userEvent.type(screen.getByLabelText('Year'), '1951')
    await userEvent.selectOptions(screen.getByLabelText('Category'), '2')
    await userEvent.click(screen.getByRole('button', { name: 'Save' }))

    expect(api.createBook).toHaveBeenCalledWith({
      title: 'Foundation', author: 'Isaac Asimov', publicationYear: 1951, pages: null, categoryId: 2
    })
    expect(await screen.findByText('Details page')).toBeInTheDocument()
  })

  it('shows the field errors returned by the backend (400)', async () => {
    api.createBook.mockRejectedValue(new api.ApiError(400, 'Validation failed', { title: 'Title is too long' }))
    renderForm()
    await screen.findByRole('option', { name: 'Science Fiction' })
    await userEvent.type(screen.getByLabelText('Title'), 'X')
    await userEvent.type(screen.getByLabelText('Author'), 'Y')
    await userEvent.selectOptions(screen.getByLabelText('Category'), '2')
    await userEvent.click(screen.getByRole('button', { name: 'Save' }))
    expect(await screen.findByText('Title is too long')).toBeInTheDocument()
    expect(screen.getByRole('alert')).toHaveTextContent('Error 400')
  })
})
