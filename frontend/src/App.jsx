import { useEffect, useState } from 'react'
import { NavLink, Navigate, Route, Routes } from 'react-router-dom'
import { api, borrarCredenciales, hayCredenciales } from './api'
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
  const [cargando, setCargando] = useState(hayCredenciales())

  // Si quedó un login guardado (por ejemplo al recargar), se valida con el back
  useEffect(() => {
    if (!hayCredenciales()) return
    api.get('/api/yo')
      .then(setUsuario)
      .catch(() => borrarCredenciales())
      .finally(() => setCargando(false))
  }, [])

  function salir() {
    borrarCredenciales()
    setUsuario(null)
  }

  if (cargando) return <p className="centro">Cargando...</p>
  if (!usuario) return <Login alIngresar={setUsuario} />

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
              <Route path="*" element={<Navigate to="/mi-informacion" />} />
            </>
          ) : (
            <>
              <Route path="/entidades" element={<Entidades esAdmin={esAdmin} />} />
              <Route path="/vigilantes" element={<Vigilantes esAdmin={esAdmin} />} />
              <Route path="/personas" element={<Personas esAdmin={esAdmin} />} />
              <Route path="/asaltos" element={<Asaltos esAdmin={esAdmin} />} />
              <Route path="/jueces" element={<Jueces esAdmin={esAdmin} />} />
              <Route path="/usuarios" element={<Usuarios esAdmin={esAdmin} />} />
              <Route path="*" element={<Navigate to="/entidades" />} />
            </>
          )}
        </Routes>
      </main>
    </>
  )
}
