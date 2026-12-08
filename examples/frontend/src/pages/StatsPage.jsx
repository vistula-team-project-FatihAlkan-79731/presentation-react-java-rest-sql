import { getStats } from '../api/client.js'
import { useApi } from '../hooks/useApi.js'
import { ErrorMessage, Loading } from '../components/Status.jsx'

export default function StatsPage() {
  const { data, loading, error, reload } = useApi(getStats, [])

  if (loading && !data) return <Loading />
  if (error) return <ErrorMessage error={error} onRetry={reload} />

  const max = Math.max(1, ...data.booksPerCategory.map((c) => c.bookCount))
  return (
    <section>
      <div className="page-header">
        <h1>Statistics</h1>
        <button type="button" onClick={reload}>Refresh</button>
      </div>
      <div className="tiles">
        <Tile label="Books" value={data.totalBooks} />
        <Tile label="Categories" value={data.totalCategories} />
        <Tile label="Average year" value={data.averagePublicationYear ?? '-'} />
        <Tile label="Total pages" value={data.totalPages} />
      </div>
      <h2>Books per category</h2>
      <ul className="bars">
        {data.booksPerCategory.map((c) => (
          <li key={c.id}>
            <span className="bar-label">{c.name}</span>
            <span className="bar" style={{ width: `${(c.bookCount / max) * 100}%` }} />
            <span className="bar-value">{c.bookCount}</span>
          </li>
        ))}
      </ul>
    </section>
  )
}

function Tile({ label, value }) {
  return <div className="tile"><div className="tile-value">{value}</div><div className="muted">{label}</div></div>
}
