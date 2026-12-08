import { useState } from 'react'
import { Link } from 'react-router-dom'
import { createCategory, deleteCategory, getCategories } from '../api/client.js'
import { useApi } from '../hooks/useApi.js'
import { ErrorMessage, Loading } from '../components/Status.jsx'

export default function CategoriesPage() {
  const categories = useApi(getCategories, [])
  const [name, setName] = useState('')
  const [error, setError] = useState(null)

  async function handleAdd(event) {
    event.preventDefault()
    setError(null)
    try {
      await createCategory({ name })
      setName('')
      categories.reload() // load again so the list (and counts) are fresh
    } catch (err) {
      setError(err)
    }
  }

  async function handleDelete(category) {
    setError(null)
    try {
      await deleteCategory(category.id)
      categories.reload()
    } catch (err) {
      setError(err) // e.g. 409 Conflict when the category still has books
    }
  }

  return (
    <section>
      <h1>Categories</h1>
      <form className="row" onSubmit={handleAdd}>
        <input aria-label="New category" placeholder="New category, e.g. Drama" value={name}
               onChange={(e) => setName(e.target.value)} />
        <button type="submit">Add category</button>
      </form>
      <ErrorMessage error={error} />
      {categories.loading && !categories.data && <Loading />}
      <ErrorMessage error={categories.error} onRetry={categories.reload} />
      {categories.data && (
        <table className="table">
          <thead><tr><th>Name</th><th>Description</th><th>Books</th><th></th></tr></thead>
          <tbody>
            {categories.data.map((c) => (
              <tr key={c.id}>
                <td><Link to={`/?categoryId=${c.id}`}>{c.name}</Link></td>
                <td>{c.description ?? '-'}</td>
                <td>{c.bookCount}</td>
                <td className="actions">
                  <button type="button" className="link danger-text" onClick={() => handleDelete(c)}>Delete</button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </section>
  )
}
