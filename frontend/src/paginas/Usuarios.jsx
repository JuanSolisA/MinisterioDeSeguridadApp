import { api } from '../api'
import { useDatos } from '../useDatos'
import Tabla from '../componentes/Tabla'
import Formulario from '../componentes/Formulario'

export default function Usuarios({ esAdmin }) {
  const [usuarios, recargar] = useDatos('/api/usuarios')
  const [vigilantes] = useDatos('/api/vigilantes')

  return (
    <section>
      <h2>Usuarios</h2>
      <div className="columnas">
        <Tabla filas={usuarios} columnas={[
          { titulo: 'Usuario', valor: (u) => u.nombreUsuario },
          { titulo: 'Rol', valor: (u) => u.rol },
          { titulo: 'Vigilante', valor: (u) => u.vigilante?.codigo || '-' },
        ]} />
        {esAdmin && (
          <Formulario titulo="Nuevo usuario"
            campos={[
              { nombre: 'nombreUsuario', etiqueta: 'Usuario' },
              { nombre: 'password', etiqueta: 'Contraseña (mínimo 6)', tipo: 'password' },
              { nombre: 'rol', etiqueta: 'Rol', tipo: 'select', opciones: [
                { valor: 'ADMINISTRADOR', texto: 'Administrador' },
                { valor: 'INVESTIGADOR', texto: 'Investigador' },
                { valor: 'VIGILANTE', texto: 'Vigilante' },
                { valor: 'CHUSMA', texto: 'Chusma'}
              ] },
              { nombre: 'vigilanteId', etiqueta: 'Vigilante (solo rol vigilante)', tipo: 'select', opcional: true,
                opciones: vigilantes.map((v) => ({ valor: v.id, texto: v.codigo })) },
            ]}
            alEnviar={async (v) => {
              await api.post('/api/usuarios', { ...v, vigilanteId: v.vigilanteId ? Number(v.vigilanteId) : null })
              recargar()
            }} />
        )}
      </div>
    </section>
  )
}
