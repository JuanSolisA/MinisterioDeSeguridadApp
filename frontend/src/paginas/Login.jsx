import { useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { ingresar } from '../api'

export default function Login({ alIngresar }) {
  const [usuario, setUsuario] = useState('')
  const [password, setPassword] = useState('')
  const [error, setError] = useState('')
  const navegar = useNavigate()

  async function enviar(evento) {
    evento.preventDefault()
    setError('')
    try {
      alIngresar(await ingresar(usuario, password))
      // replace: el login no queda en el historial, así "atrás" no vuelve a esta pantalla
      navegar('/', { replace: true })
    } catch (e) {
      setPassword('')
      setError(e.message === 'Failed to fetch' ? 'No se pudo conectar con el servidor' : e.message)
    }
  }

  return (
    <form className="login" onSubmit={enviar}>
      <h2>Ministerio de Seguridad</h2>
      <label>Usuario<input value={usuario} onChange={(e) => setUsuario(e.target.value)} autoFocus /></label>
      <label>Contraseña<input type="password" value={password} onChange={(e) => setPassword(e.target.value)} /></label>
      <button type="submit">Ingresar</button>
      {error && <p className="error">{error}</p>}
    </form>
  )
}
