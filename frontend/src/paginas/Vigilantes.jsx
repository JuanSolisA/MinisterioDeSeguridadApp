import { useState } from 'react'
import { api } from '../api'
import { useDatos } from '../useDatos'
import Tabla from '../componentes/Tabla'
import Formulario from '../componentes/Formulario'
import { fechaArgentina } from '../fechas'

export default function Vigilantes({ esAdmin }) {
  const [vigilantes, recargarVigilantes] = useDatos('/api/vigilantes')
  const [sucursales] = useDatos('/api/sucursales')
  const [elegido, setElegido] = useState(null)
  const [contrataciones, recargarContrataciones] = useDatos(elegido && `/api/vigilantes/${elegido.id}/contrataciones`)

  return (
    <section>
      <h2>Vigilantes</h2>
      <div className="columnas">
        <div>
          <Tabla filas={vigilantes} alElegir={setElegido} elegida={elegido} columnas={[
            { titulo: 'Código', valor: (v) => v.codigo },
            { titulo: 'Edad', valor: (v) => v.edad },
          ]} />
          <p className="ayuda">Hacé click en un vigilante para ver sus contrataciones.</p>
        </div>
        {esAdmin && (
          <div>
            <Formulario titulo="Nuevo vigilante"
              campos={[
                { nombre: 'codigo', etiqueta: 'Código' },
                { nombre: 'edad', etiqueta: 'Edad', tipo: 'number' },
              ]}
              alEnviar={async (v) => { await api.post('/api/vigilantes', { ...v, edad: Number(v.edad) }); recargarVigilantes() }} />
            <Formulario titulo="Contratar vigilante" textoBoton="Contratar"
              campos={[
                { nombre: 'vigilanteId', etiqueta: 'Vigilante', tipo: 'select',
                  opciones: vigilantes.map((v) => ({ valor: v.id, texto: v.codigo })) },
                { nombre: 'sucursalId', etiqueta: 'Sucursal', tipo: 'select',
                  opciones: sucursales.map((s) => ({ valor: s.id, texto: `${s.codigo} (${s.entidad.codigo})` })) },
                { nombre: 'fecha', etiqueta: 'Fecha', tipo: 'date' },
                { nombre: 'conArma', etiqueta: 'Con arma', tipo: 'checkbox' },
              ]}
              alEnviar={async (v) => {
                await api.post('/api/contrataciones', { ...v, vigilanteId: Number(v.vigilanteId), sucursalId: Number(v.sucursalId) })
                recargarContrataciones()
              }} />
          </div>
        )}
      </div>

      {elegido && (
        <>
          <h2>Contrataciones de {elegido.codigo}</h2>
          <Tabla filas={contrataciones} columnas={[
            { titulo: 'Fecha', valor: (c) => fechaArgentina(c.fecha) },
            { titulo: 'Entidad', valor: (c) => c.sucursal.entidad.codigo },
            { titulo: 'Sucursal', valor: (c) => c.sucursal.codigo },
            { titulo: 'Con arma', valor: (c) => (c.conArma ? 'Sí' : 'No') },
          ]} />
        </>
      )}
    </section>
  )
}
