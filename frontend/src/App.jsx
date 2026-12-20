import { useEffect, useState } from 'react'
import { NavLink, Navigate, Route, Routes, useNavigate } from 'react-router-dom'
import { api, borrarToken, hayToken } from './api'
import Login from './paginas/Login'
import Entidades from './paginas/Entidades'
import Vigilantes from './paginas/Vigilantes'
import Personas from './paginas/Personas'
import Asaltos from './paginas/Asaltos'
import Jueces from './paginas/Jueces'
import Usuarios from './paginas/Usuarios'
import MiInformacion from './paginas/MiInformacion'

export default function App() {
  const [usuario, setUsuario] = useState(null)   // { nombreUsuario, rol }
  const [cargando, setCargando] = useState(hayToken())
  const navegar = useNavigate()

  // Si quedó un token guardado (por ejemplo al recargar), se valida con el back
  useEffect(() => {
    if (!hayToken()) return
    api.get('/api/yo')
      .then(setUsuario)
      .catch(() => borrarToken())
      .finally(() => setCargando(false))
  }, [])

  // Salir: se borra el token y se va a /login reemplazando el historial
  function salir() {
    borrarToken()
    setUsuario(null)
    navegar('/login', { replace: true })
  }

  if (cargando) return <p className="centro">Cargando...</p>

  // Sin usuario logueado, cualquier URL lleva a /login
  if (!usuario) {
    return (
      <Routes>
        <Route path="/login" element={<Login alIngresar={setUsuario} />} />
        <Route path="*" element={<Navigate to="/login" replace />} />
      </Routes>
    )
  }

  const esVigilante = usuario.rol === 'VIGILANTE'
  const esAdmin = usuario.rol === 'ADMINISTRADOR'

  return (
    <>
      <header>
        <strong>Ministerio de Seguridad</strong>
        <nav>
          {esVigilante ? (
            <NavLink to="/mi-informacion">Mi información</NavLink>
          ) : (
            <>
              <NavLink to="/entidades">Entidades</NavLink>
              <NavLink to="/vigilantes">Vigilantes</NavLink>
              <NavLink to="/personas">Personas y bandas</NavLink>
              <NavLink to="/asaltos">Asaltos y casos</NavLink>
              <NavLink to="/jueces">Jueces</NavLink>
              <NavLink to="/usuarios">Usuarios</NavLink>
            </>
          )}
        </nav>
        <span>{usuario.nombreUsuario} ({usuario.rol.toLowerCase()}) <button onClick={salir}>Salir</button></span>
      </header>
      <main>
        <Routes>
          {esVigilante ? (
            <>
              <Route path="/mi-informacion" element={<MiInformacion />} />
              <Route path="*" element={<Navigate to="/mi-informacion" replace />} />
            </>
          ) : (
            <>
              <Route path="/entidades" element={<Entidades esAdmin={esAdmin} />} />
              <Route path="/vigilantes" element={<Vigilantes esAdmin={esAdmin} />} />
              <Route path="/personas" element={<Personas esAdmin={esAdmin} />} />
              <Route path="/asaltos" element={<Asaltos esAdmin={esAdmin} />} />
              <Route path="/jueces" element={<Jueces esAdmin={esAdmin} />} />
              <Route path="/usuarios" element={<Usuarios esAdmin={esAdmin} />} />
              <Route path="*" element={<Navigate to="/entidades" replace />} />
            </>
          )}
        </Routes>
      </main>
    </>
  )
}
