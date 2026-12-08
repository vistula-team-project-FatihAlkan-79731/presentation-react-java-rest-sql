import { useCallback, useEffect, useState } from 'react'

/**
 * Loads data with an API function and keeps three pieces of state:
 * data, loading and error. `reload()` loads again (for example after a mutation).
 * The effect runs again when one of the dependencies changes.
 */
export function useApi(loader, deps) {
  const [data, setData] = useState(null)
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState(null)
  const [version, setVersion] = useState(0)

  // eslint-disable-next-line react-hooks/exhaustive-deps
  const load = useCallback(loader, deps)

  useEffect(() => {
    let ignore = false // protects against old responses arriving after new ones
    setLoading(true)
    setError(null)
    load()
      .then((result) => { if (!ignore) setData(result) })
      .catch((err) => { if (!ignore) setError(err) })
      .finally(() => { if (!ignore) setLoading(false) })
    return () => { ignore = true }
  }, [load, version])

  const reload = useCallback(() => setVersion((v) => v + 1), [])
  return { data, loading, error, reload, setData }
}
