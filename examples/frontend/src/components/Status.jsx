export function Loading({ text = 'Loading...' }) {
  return <p className="status" role="status">{text}</p>
}

export function ErrorMessage({ error, onRetry }) {
  if (!error) return null
  return (
    <div className="error" role="alert">
      <strong>{error.status ? `Error ${error.status}: ` : 'Error: '}</strong>
      {error.message}
      {onRetry && <button type="button" className="link" onClick={onRetry}>Try again</button>}
    </div>
  )
}
