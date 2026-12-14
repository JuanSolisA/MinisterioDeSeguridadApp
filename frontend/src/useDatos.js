import { useCallback, useEffect, useState } from 'react'
import { api } from './api'

// Trae una lista del backend y permite recargarla después de crear algo
export function useDatos(ruta) {
  const [datos, setDatos] = useState([])
  const [error, setError] = useState('')

  const recargar = useCallback(() => {
    if (!ruta) return setDatos([])
    api.get(ruta).then(setDatos).catch((e) => setError(e.message))
  }, [ruta])

  useEffect(recargar, [recargar])
  return [datos, recargar, error]
}
