import { describe, expect, it, vi, beforeEach } from 'vitest'
import { render, screen, within } from '@testing-library/react'
import userEvent from '@testing-library/user-event'
import { MemoryRouter } from 'react-router-dom'
import BookListPage from '../pages/BookListPage.jsx'
import * as api from '../api/client.js'

vi.mock('../api/client.js', async (original) => ({
  ...(await original()),
  getCategories: vi.fn(),
  getBooks: vi.fn(),
  deleteBook: vi.fn()
}))

const BOOKS = [
  { id: 5, title: 'Solaris', author: 'Stanislaw Lem', publicationYear: 1961, categoryName: 'Science Fiction' },
  { id: 11, title: 'The Hobbit', author: 'J. R. R. Tolkien', publicationYear: 1937, categoryName: 'Fantasy' }
]

describe('BookListPage', () => {
  beforeEach(() => {
    api.getCategories.mockResolvedValue([{ id: 2, name: 'Science Fiction' }, { id: 4, name: 'Fantasy' }])
    api.getBooks.mockResolvedValue(BOOKS)
    api.deleteBook.mockResolvedValue(null)
  })

  it('shows loading first and then the books', async () => {
    render(<MemoryRouter><BookListPage /></MemoryRouter>)
    expect(screen.getByRole('status')).toHaveTextContent('Loading')
    expect(await screen.findByText('Solaris')).toBeInTheDocument()
    expect(screen.getByText('2 book(s) shown')).toBeInTheDocument()
  })

  it('loads again with the category filter', async () => {
    render(<MemoryRouter><BookListPage /></MemoryRouter>)
    await screen.findByRole('option', { name: 'Fantasy' })
    await userEvent.selectOptions(screen.getByLabelText('Category'), '4')
    expect(api.getBooks).toHaveBeenLastCalledWith({ categoryId: '4', q: '' })
  })

  it('removes the row after a confirmed delete', async () => {
    render(<MemoryRouter><BookListPage /></MemoryRouter>)
    const row = (await screen.findByText('Solaris')).closest('tr')
    await userEvent.click(within(row).getByRole('button', { name: 'Delete' }))
    await userEvent.click(within(row).getByRole('button', { name: 'Confirm delete' }))
    expect(api.deleteBook).toHaveBeenCalledWith(5)
    expect(screen.queryByText('Solaris')).not.toBeInTheDocument()
    expect(screen.getByText('"Solaris" was deleted.')).toBeInTheDocument()
  })

  it('shows an error message when the server cannot be reached', async () => {
    api.getBooks.mockRejectedValue(new api.ApiError(0, 'Cannot reach the server. Is the backend running?'))
    render(<MemoryRouter><BookListPage /></MemoryRouter>)
    expect(await screen.findByRole('alert')).toHaveTextContent('Cannot reach the server')
  })
})
