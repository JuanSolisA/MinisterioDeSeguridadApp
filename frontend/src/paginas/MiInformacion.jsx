import { useEffect, useState } from 'react'
import { api } from '../api'
import Tabla from '../componentes/Tabla'
import { fechaArgentina } from '../fechas'

export default function MiInformacion() {
  const [info, setInfo] = useState(null)
  const [error, setError] = useState('')

  useEffect(() => {
    api.get('/api/mi-informacion').then(setInfo).catch((e) => setError(e.message))
  }, [])

  if (error) return <p className="error">{error}</p>
  if (!info) return <p>Cargando...</p>

  return (
    <section>
      <h2>Mi información</h2>
      <p>Código: <strong>{info.vigilante.codigo}</strong> · Edad: <strong>{info.vigilante.edad}</strong></p>
      <h3>Mis contrataciones</h3>
      <Tabla filas={info.contrataciones} columnas={[
        { titulo: 'Fecha', valor: (c) => fechaArgentina(c.fecha) },
        { titulo: 'Entidad', valor: (c) => c.sucursal.entidad.codigo },
        { titulo: 'Sucursal', valor: (c) => `${c.sucursal.codigo} - ${c.sucursal.domicilio}` },
        { titulo: 'Con arma', valor: (c) => (c.conArma ? 'Sí' : 'No') },
      ]} />
    </section>
  )
}
