import { useEffect, useState } from 'react'
import { Link, useNavigate, useParams } from 'react-router-dom'
import { createBook, getBook, getCategories, updateBook } from '../api/client.js'
import { useApi } from '../hooks/useApi.js'
import { ErrorMessage, Loading } from '../components/Status.jsx'

const EMPTY = { title: '', author: '', publicationYear: '', pages: '', categoryId: '' }

/** Simple checks in the browser. The backend checks the same rules again. */
export function validate(form) {
  const errors = {}
  if (!form.title.trim()) errors.title = 'Title is required'
  if (!form.author.trim()) errors.author = 'Author is required'
  if (form.publicationYear !== '' && (form.publicationYear < 0 || form.publicationYear > 2100)) {
    errors.publicationYear = 'Year must be between 0 and 2100'
  }
  if (form.pages !== '' && Number(form.pages) <= 0) errors.pages = 'Pages must be a positive number'
  if (!form.categoryId) errors.categoryId = 'Category is required'
  return errors
}

export default function BookFormPage() {
  const { id } = useParams()          // undefined on /books/new
  const editing = Boolean(id)
  const navigate = useNavigate()

  const categories = useApi(getCategories, [])
  const [form, setForm] = useState(EMPTY) // controlled form: React state is the single source of truth
  const [errors, setErrors] = useState({})
  const [serverError, setServerError] = useState(null)
  const [saving, setSaving] = useState(false)
  const [loadingBook, setLoadingBook] = useState(editing)

  // In edit mode: load the book once and copy it into the form
  useEffect(() => {
    if (!editing) return
    getBook(id)
      .then((book) => setForm({
        title: book.title, author: book.author,
        publicationYear: book.publicationYear ?? '', pages: book.pages ?? '',
        categoryId: String(book.categoryId)
      }))
      .catch(setServerError)
      .finally(() => setLoadingBook(false))
  }, [id, editing])

  function handleChange(event) {
    const { name, value } = event.target
    setForm((current) => ({ ...current, [name]: value }))
  }

  async function handleSubmit(event) {
    event.preventDefault()
    const found = validate(form)
    setErrors(found)
    if (Object.keys(found).length > 0) return

    const payload = {
      title: form.title.trim(),
      author: form.author.trim(),
      publicationYear: form.publicationYear === '' ? null : Number(form.publicationYear),
      pages: form.pages === '' ? null : Number(form.pages),
      categoryId: Number(form.categoryId)
    }
    setSaving(true)
    setServerError(null)
    try {
      const saved = editing ? await updateBook(id, payload) : await createBook(payload)
      navigate(`/books/${saved.id}`)
    } catch (err) {
      setServerError(err)
      if (err.fieldErrors) setErrors(err.fieldErrors) // show the backend's validation messages
    } finally {
      setSaving(false)
    }
  }

  if (loadingBook) return <Loading />

  return (
    <section className="card">
      <h1>{editing ? 'Edit book' : 'Add a book'}</h1>
      <ErrorMessage error={serverError} />
      <form onSubmit={handleSubmit} noValidate>
        <Field label="Title" name="title" value={form.title} error={errors.title} onChange={handleChange} />
        <Field label="Author" name="author" value={form.author} error={errors.author} onChange={handleChange} />
        <div className="row">
          <Field label="Year" name="publicationYear" type="number" value={form.publicationYear}
                 error={errors.publicationYear} onChange={handleChange} />
          <Field label="Pages" name="pages" type="number" value={form.pages}
                 error={errors.pages} onChange={handleChange} />
        </div>
        <label className="field">
          Category
          <select name="categoryId" value={form.categoryId} onChange={handleChange}>
            <option value="">Choose a category...</option>
            {categories.data?.map((c) => <option key={c.id} value={c.id}>{c.name}</option>)}
          </select>
          {errors.categoryId && <span className="field-error">{errors.categoryId}</span>}
        </label>
        <div className="row">
          <button type="submit" disabled={saving}>{saving ? 'Saving...' : 'Save'}</button>
          <Link to={editing ? `/books/${id}` : '/'}>Cancel</Link>
        </div>
      </form>
    </section>
  )
}

function Field({ label, name, value, error, onChange, type = 'text' }) {
  return (
    <label className="field">
      {label}
      <input name={name} type={type} value={value} onChange={onChange} aria-invalid={Boolean(error)} />
      {error && <span className="field-error">{error}</span>}
    </label>
  )
}
