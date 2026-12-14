import { api } from '../api'
import { useDatos } from '../useDatos'
import Tabla from '../componentes/Tabla'
import Formulario from '../componentes/Formulario'

export default function Jueces({ esAdmin }) {
  const [jueces, recargar] = useDatos('/api/jueces')

  return (
    <section>
      <h2>Jueces</h2>
      <div className="columnas">
        <Tabla filas={jueces} columnas={[
          { titulo: 'Clave interna', valor: (j) => j.claveInterna },
          { titulo: 'Nombre', valor: (j) => j.nombre },
          { titulo: 'Años de servicio', valor: (j) => j.aniosServicio },
        ]} />
        {esAdmin && (
          <Formulario titulo="Nuevo juez"
            campos={[
              { nombre: 'claveInterna', etiqueta: 'Clave interna' },
              { nombre: 'nombre', etiqueta: 'Nombre' },
              { nombre: 'aniosServicio', etiqueta: 'Años de servicio', tipo: 'number' },
            ]}
            alEnviar={async (v) => {
              await api.post('/api/jueces', { ...v, aniosServicio: Number(v.aniosServicio) })
              recargar()
            }} />
        )}
      </div>
    </section>
  )
}