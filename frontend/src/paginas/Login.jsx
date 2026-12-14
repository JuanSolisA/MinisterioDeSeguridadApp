import { useState } from 'react'
import { api, borrarCredenciales, guardarCredenciales } from '../api'

export default function Login({ alIngresar }) {
  const [usuario, setUsuario] = useState('')
  const [password, setPassword] = useState('')
  const [error, setError] = useState('')

  async function ingresar(evento) {
    evento.preventDefault()
    setError('')
    guardarCredenciales(usuario, password)
    try {
      alIngresar(await api.get('/api/yo'))
    } catch (e) {
      borrarCredenciales()
      setError(e.message === 'Failed to fetch' ? 'No se pudo conectar con el servidor' : e.message)
    }
  }

  return (
    <form className="login" onSubmit={ingresar}>
      <h2>Ministerio de Seguridad</h2>
      <label>Usuario<input value={usuario} onChange={(e) => setUsuario(e.target.value)} autoFocus /></label>
      <label>Contraseña<input type="password" value={password} onChange={(e) => setPassword(e.target.value)} /></label>
      <button type="submit">Ingresar</button>
      {error && <p className="error">{error}</p>}
    </form>
  )
}
