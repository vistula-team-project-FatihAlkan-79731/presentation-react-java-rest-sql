// Small API client: one place for the base URL, JSON handling and errors.

const BASE_URL = import.meta.env.VITE_API_URL ?? ''

/** Error thrown for every non-2xx response. */
export class ApiError extends Error {
  constructor(status, message, fieldErrors = null) {
    super(message)
    this.name = 'ApiError'
    this.status = status
    this.fieldErrors = fieldErrors
  }
}

export async function request(path, { method = 'GET', body } = {}) {
  let response
  try {
    response = await fetch(BASE_URL + path, {
      method,
      headers: body ? { 'Content-Type': 'application/json' } : {},
      body: body ? JSON.stringify(body) : undefined
    })
  } catch {
    throw new ApiError(0, 'Cannot reach the server. Is the backend running?')
  }

  if (response.status === 204) return null

  const data = await response.json().catch(() => null)
  if (!response.ok) {
    throw new ApiError(response.status, data?.message ?? `Request failed (${response.status})`, data?.fieldErrors)
  }
  return data
}

// ---- Books ----
export function getBooks({ categoryId = '', q = '' } = {}) {
  const params = new URLSearchParams()
  if (categoryId) params.set('categoryId', categoryId)
  if (q) params.set('q', q)
  const query = params.toString()
  return request('/api/books' + (query ? `?${query}` : ''))
}
export const getBook = (id) => request(`/api/books/${id}`)
export const createBook = (book) => request('/api/books', { method: 'POST', body: book })
export const updateBook = (id, book) => request(`/api/books/${id}`, { method: 'PUT', body: book })
export const deleteBook = (id) => request(`/api/books/${id}`, { method: 'DELETE' })

// ---- Categories and statistics ----
export const getCategories = () => request('/api/categories')
export const createCategory = (category) => request('/api/categories', { method: 'POST', body: category })
export const deleteCategory = (id) => request(`/api/categories/${id}`, { method: 'DELETE' })
export const getStats = () => request('/api/stats')
