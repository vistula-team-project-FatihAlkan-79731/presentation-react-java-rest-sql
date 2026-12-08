import { useState } from 'react'
import { Link, useSearchParams } from 'react-router-dom'
import { deleteBook, getBooks, getCategories } from '../api/client.js'
import { useApi } from '../hooks/useApi.js'
import { ErrorMessage, Loading } from '../components/Status.jsx'

export default function BookListPage() {
  // Filters live in the URL (?categoryId=2&q=lem), so they survive a refresh
  const [searchParams, setSearchParams] = useSearchParams()
  const categoryId = searchParams.get('categoryId') ?? ''
  const q = searchParams.get('q') ?? ''

  const categories = useApi(getCategories, [])
  const books = useApi(() => getBooks({ categoryId, q }), [categoryId, q])
  const [deleteError, setDeleteError] = useState(null)
  const [message, setMessage] = useState('')

  function updateFilter(name, value) {
    const next = new URLSearchParams(searchParams)
    if (value) next.set(name, value)
    else next.delete(name)
    setSearchParams(next)
  }

  async function handleDelete(book) {
    setDeleteError(null)
    try {
      await deleteBook(book.id)
      // update the state right after the mutation: remove the row without a new request
      books.setData((current) => current.filter((b) => b.id !== book.id))
      setMessage(`"${book.title}" was deleted.`)
    } catch (err) {
      setDeleteError(err)
    }
  }

  return (
    <section>
      <div className="page-header">
        <h1>Books</h1>
        <Link to="/books/new" className="button">+ Add book</Link>
      </div>

      <div className="filters">
        <label>
          Search
          <input type="search" placeholder="Title or author" value={q}
                 onChange={(e) => updateFilter('q', e.target.value)} />
        </label>
        <label>
          Category
          <select value={categoryId} onChange={(e) => updateFilter('categoryId', e.target.value)}>
            <option value="">All categories</option>
            {categories.data?.map((c) => <option key={c.id} value={c.id}>{c.name}</option>)}
          </select>
        </label>
      </div>

      {message && <p className="success" role="status">{message}</p>}
      <ErrorMessage error={deleteError} />
      <ErrorMessage error={books.error} onRetry={books.reload} />
      {books.loading && !books.data && <Loading />}

      {books.data && (
        books.data.length === 0
          ? <p className="status">No books match the filters.</p>
          : (
            <table className="table">
              <thead>
                <tr><th>Title</th><th>Author</th><th>Year</th><th>Category</th><th></th></tr>
              </thead>
              <tbody>
                {books.data.map((book) => (
                  <tr key={book.id}>
                    <td><Link to={`/books/${book.id}`}>{book.title}</Link></td>
                    <td>{book.author}</td>
                    <td>{book.publicationYear ?? '-'}</td>
                    <td><span className="badge">{book.categoryName}</span></td>
                    <td className="actions">
                      <Link to={`/books/${book.id}/edit`}>Edit</Link>
                      <DeleteButton onConfirm={() => handleDelete(book)} />
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          )
      )}
      {books.data && <p className="muted">{books.data.length} book(s) shown</p>}
    </section>
  )
}

/** First click asks, second click deletes. */
function DeleteButton({ onConfirm }) {
  const [asking, setAsking] = useState(false)
  return asking
    ? <button type="button" className="danger" onClick={onConfirm}>Confirm delete</button>
    : <button type="button" className="link danger-text" onClick={() => setAsking(true)}>Delete</button>
}
