import { useState } from 'react'
import { api } from '../api'
import { useDatos } from '../useDatos'
import Tabla from '../componentes/Tabla'
import Formulario from '../componentes/Formulario'

export default function Entidades({ esAdmin }) {
  const [entidades, recargarEntidades] = useDatos('/api/entidades')
  const [elegida, setElegida] = useState(null)
  const [sucursales, recargarSucursales] = useDatos(elegida && `/api/entidades/${elegida.id}/sucursales`)

  return (
    <section>
      <h2>Entidades</h2>
      <div className="columnas">
        <div>
          <Tabla filas={entidades} alElegir={setElegida} elegida={elegida} columnas={[
            { titulo: 'Código', valor: (e) => e.codigo },
            { titulo: 'Domicilio central', valor: (e) => e.domicilioCentral },
          ]} />
          <p className="ayuda">Hacé click en una entidad para ver sus sucursales.</p>
        </div>
        {esAdmin && (
          <Formulario titulo="Nueva entidad"
            campos={[
              { nombre: 'codigo', etiqueta: 'Código' },
              { nombre: 'domicilioCentral', etiqueta: 'Domicilio central' },
            ]}
            alEnviar={async (v) => { await api.post('/api/entidades', v); recargarEntidades() }} />
        )}
      </div>

      {elegida && (
        <>
          <h2>Sucursales de {elegida.codigo}</h2>
          <div className="columnas">
            <Tabla filas={sucursales} columnas={[
              { titulo: 'Código', valor: (s) => s.codigo },
              { titulo: 'Domicilio', valor: (s) => s.domicilio },
              { titulo: 'Empleados', valor: (s) => s.cantidadEmpleados },
            ]} />
            {esAdmin && (
              <Formulario titulo="Nueva sucursal"
                campos={[
                  { nombre: 'codigo', etiqueta: 'Código' },
                  { nombre: 'domicilio', etiqueta: 'Domicilio' },
                  { nombre: 'cantidadEmpleados', etiqueta: 'Cantidad de empleados', tipo: 'number' },
                ]}
                alEnviar={async (v) => {
                  await api.post(`/api/entidades/${elegida.id}/sucursales`, { ...v, cantidadEmpleados: Number(v.cantidadEmpleados) })
                  recargarSucursales()
                }} />
            )}
          </div>
        </>
      )}
    </section>
  )
}
