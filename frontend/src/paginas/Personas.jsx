import { useState } from 'react'
import { api } from '../api'
import { useDatos } from '../useDatos'
import Tabla from '../componentes/Tabla'
import Formulario from '../componentes/Formulario'

export default function Personas({ esAdmin }) {
  const [personas, recargarPersonas] = useDatos('/api/personas')
  const [bandas, recargarBandas] = useDatos('/api/bandas')
  const [editando, setEditando] = useState(null)   // id de la banda que se está editando
  const [miembros, setMiembros] = useState('')
  const [error, setError] = useState('')

  function empezarEdicion(banda) {
    setEditando(banda.id)
    setMiembros(banda.cantidadMiembros)
    setError('')
  }

  async function guardarMiembros(id) {
    try {
      await api.put(`/api/bandas/${id}/miembros`, { cantidadMiembros: Number(miembros) })
      setEditando(null)
      recargarBandas()
      recargarPersonas()   // las personas muestran su banda
    } catch (e) {
      setError(e.message)
    }
  }

  // Columna "Miembros": muestra el número, y si es admin, un botón para editarlo
  function celdaMiembros(b) {
    if (editando !== b.id) {
      return (
        <>
          {b.cantidadMiembros}
          {esAdmin && <button className="chico" onClick={() => empezarEdicion(b)}>Editar</button>}
        </>
      )
    }
    return (
      <>
        <input type="number" min="1" value={miembros} onChange={(e) => setMiembros(e.target.value)} className="chico" />
        <button className="chico" onClick={() => guardarMiembros(b.id)}>Guardar</button>
        <button className="chico" onClick={() => setEditando(null)}>Cancelar</button>
      </>
    )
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
        <Tabla filas={bandas} columnas={[
          { titulo: 'Número', valor: (b) => b.numero },
          { titulo: 'Miembros', valor: celdaMiembros },
        ]} />
        {error && <p className="error">{error}</p>}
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
