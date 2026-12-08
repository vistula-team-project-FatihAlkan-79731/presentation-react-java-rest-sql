import { Link, useParams } from 'react-router-dom'
import { getBook } from '../api/client.js'
import { useApi } from '../hooks/useApi.js'
import { ErrorMessage, Loading } from '../components/Status.jsx'

export default function BookDetailsPage() {
  const { id } = useParams()
  const { data: book, loading, error } = useApi(() => getBook(id), [id])

  if (loading) return <Loading />
  if (error) return <><ErrorMessage error={error} /><Link to="/">Back to the list</Link></>

  return (
    <section className="card">
      <h1>{book.title}</h1>
      <dl className="details">
        <dt>Author</dt><dd>{book.author}</dd>
        <dt>Year</dt><dd>{book.publicationYear ?? '-'}</dd>
        <dt>Pages</dt><dd>{book.pages ?? '-'}</dd>
        <dt>Category</dt><dd><span className="badge">{book.categoryName}</span></dd>
      </dl>
      <div className="row">
        <Link to={`/books/${book.id}/edit`} className="button">Edit</Link>
        <Link to="/">Back to the list</Link>
      </div>
    </section>
  )
}
