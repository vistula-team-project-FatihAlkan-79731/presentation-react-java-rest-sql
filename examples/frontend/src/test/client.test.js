import { afterEach, describe, expect, it, vi } from 'vitest'
import { ApiError, createBook, getBooks } from '../api/client.js'

function mockFetch(status, body) {
  global.fetch = vi.fn().mockResolvedValue({
    ok: status >= 200 && status < 300,
    status,
    json: () => Promise.resolve(body)
  })
}

afterEach(() => vi.restoreAllMocks())

describe('API client', () => {
  it('builds the query string from the filters', async () => {
    mockFetch(200, [])
    await getBooks({ categoryId: 2, q: 'lem' })
    expect(fetch).toHaveBeenCalledWith('/api/books?categoryId=2&q=lem', expect.anything())
  })

  it('sends JSON for POST', async () => {
    mockFetch(201, { id: 14 })
    await createBook({ title: 'Dune' })
    const [, options] = fetch.mock.calls[0]
    expect(options.method).toBe('POST')
    expect(options.headers['Content-Type']).toBe('application/json')
    expect(JSON.parse(options.body)).toEqual({ title: 'Dune' })
  })

  it('turns an error response into ApiError with field errors', async () => {
    mockFetch(400, { message: 'Validation failed', fieldErrors: { title: 'Title is required' } })
    const error = await createBook({}).catch((e) => e)
    expect(error).toBeInstanceOf(ApiError)
    expect(error.status).toBe(400)
    expect(error.fieldErrors.title).toBe('Title is required')
  })

  it('reports a network problem', async () => {
    global.fetch = vi.fn().mockRejectedValue(new TypeError('Failed to fetch'))
    const error = await getBooks().catch((e) => e)
    expect(error.status).toBe(0)
    expect(error.message).toMatch(/Cannot reach the server/)
  })
})
