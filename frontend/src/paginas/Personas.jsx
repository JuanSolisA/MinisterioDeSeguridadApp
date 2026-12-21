import { useState } from 'react'
import { api } from '../api'
import { useDatos } from '../useDatos'
import Tabla from '../componentes/Tabla'
import Formulario from '../componentes/Formulario'

export default function Personas({ esAdmin }) {
  const [personas, recargarPersonas] = useDatos('/api/personas')
  const [bandas, recargarBandas] = useDatos('/api/bandas')

  // Edición de la cantidad de miembros: qué banda se está editando y el valor nuevo
  const [editando, setEditando] = useState(null)
  const [nuevaCantidad, setNuevaCantidad] = useState('')
  const [errorBanda, setErrorBanda] = useState('')

  function empezarEdicion(banda) {
    setEditando(banda.id)
    setNuevaCantidad(banda.cantidadMiembros)
    setErrorBanda('')
  }

  async function guardarMiembros(banda) {
    try {
      await api.put(`/api/bandas/${banda.id}/miembros`, { cantidadMiembros: Number(nuevaCantidad) })
      setEditando(null)
      recargarBandas()
    } catch (e) {
      setErrorBanda(e.message)
    }
  }

  return (
    <section>
      <h2>Personas detenidas</h2>
      <div className="columnas">
        <Tabla filas={personas} columnas={[
          { titulo: 'Código', valor: (p) => p.codigo },
          { titulo: 'Nombre completo', valor: (p) => p.nombreCompleto },
          { titulo: 'Banda', valor: (p) => (p.banda ? `N° ${p.banda.numero}` : '-') },
        ]} />
        {esAdmin && (
          <Formulario titulo="Nueva persona"
            campos={[
              { nombre: 'codigo', etiqueta: 'Código' },
              { nombre: 'nombreCompleto', etiqueta: 'Nombre completo' },
              { nombre: 'bandaId', etiqueta: 'Banda', tipo: 'select', opcional: true,
                opciones: bandas.map((b) => ({ valor: b.id, texto: `N° ${b.numero}` })) },
            ]}
            alEnviar={async (v) => {
              await api.post('/api/personas', { ...v, bandaId: v.bandaId ? Number(v.bandaId) : null })
              recargarPersonas()
            }} />
        )}
      </div>

      <h2>Bandas</h2>
      <div className="columnas">
        <div>
          <Tabla filas={bandas} columnas={[
            { titulo: 'Número', valor: (b) => b.numero },
            { titulo: 'Miembros', valor: (b) => (editando === b.id
                ? <input type="number" min="1" value={nuevaCantidad} autoFocus
                    onChange={(e) => setNuevaCantidad(e.target.value)} style={{ width: '5rem' }} />
                : b.cantidadMiembros) },
            // La columna de acciones solo la ve el administrador
            ...(esAdmin ? [{ titulo: 'Acciones', valor: (b) => (editando === b.id
                ? <>
                    <button onClick={() => guardarMiembros(b)}>Guardar</button>{' '}
                    <button onClick={() => setEditando(null)} style={{ background: '#888' }}>Cancelar</button>
                  </>
                : <button onClick={() => empezarEdicion(b)}>Editar miembros</button>) }] : []),
          ]} />
          {errorBanda && <p className="error">{errorBanda}</p>}
        </div>
        {esAdmin && (
          <Formulario titulo="Nueva banda"
            campos={[
              { nombre: 'numero', etiqueta: 'Número de banda', tipo: 'number' },
              { nombre: 'cantidadMiembros', etiqueta: 'Cantidad de miembros', tipo: 'number' },
            ]}
            alEnviar={async (v) => {
              await api.post('/api/bandas', { numero: Number(v.numero), cantidadMiembros: Number(v.cantidadMiembros) })
              recargarBandas()
            }} />
        )}
      </div>
    </section>
  )
}
