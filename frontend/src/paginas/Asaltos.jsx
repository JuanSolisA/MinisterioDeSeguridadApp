import { useState } from 'react'
import { api } from '../api'
import { useDatos } from '../useDatos'
import Tabla from '../componentes/Tabla'
import Formulario from '../componentes/Formulario'
import { fechaArgentina } from '../fechas'

export default function Asaltos({ esAdmin }) {
  const [asaltos, recargarAsaltos] = useDatos('/api/asaltos')
  const [casos, recargarCasos] = useDatos('/api/casos')
  const [personas] = useDatos('/api/personas')
  const [sucursales] = useDatos('/api/sucursales')
  const [jueces] = useDatos('/api/jueces')
  const [casoElegido, setCasoElegido] = useState(null)

  const textoAsalto = (a) => `${a.persona.nombreCompleto} - ${a.sucursal.codigo} - ${fechaArgentina(a.fecha)}`

  return (
    <section>
      <h2>Asaltos</h2>
      <div className="columnas">
        <Tabla filas={asaltos} columnas={[
          { titulo: 'Fecha', valor: (a) => fechaArgentina(a.fecha) },
          { titulo: 'Persona', valor: (a) => a.persona.nombreCompleto },
          { titulo: 'Sucursal', valor: (a) => `${a.sucursal.codigo} (${a.sucursal.entidad.codigo})` },
        ]} />
        {esAdmin && (
          <Formulario titulo="Registrar asalto"
            campos={[
              { nombre: 'personaId', etiqueta: 'Persona', tipo: 'select',
                opciones: personas.map((p) => ({ valor: p.id, texto: `${p.codigo} - ${p.nombreCompleto}` })) },
              { nombre: 'sucursalId', etiqueta: 'Sucursal', tipo: 'select',
                opciones: sucursales.map((s) => ({ valor: s.id, texto: `${s.codigo} (${s.entidad.codigo})` })) },
              { nombre: 'fecha', etiqueta: 'Fecha', tipo: 'date' },
            ]}
            alEnviar={async (v) => {
              await api.post('/api/asaltos', { ...v, personaId: Number(v.personaId), sucursalId: Number(v.sucursalId) })
              recargarAsaltos()
            }} />
        )}
      </div>

      <h2>Casos judiciales</h2>
      <div className="columnas">
        <Tabla filas={casos} columnas={[
          { titulo: 'Asalto', valor: (c) => textoAsalto(c.asalto) },
          { titulo: 'Juez', valor: (c) => c.juez.nombre },
          { titulo: 'Condenado', valor: (c) => (c.condenado ? 'Sí' : 'No') },
          { titulo: 'Meses de condena', valor: (c) => (c.condenado ? c.mesesCondena : '-') },
        ]} alElegir={esAdmin ? setCasoElegido : undefined}
            elegida={casoElegido} />
        {esAdmin && (
          <><Formulario titulo="Registrar caso"
            campos={[
              { nombre: 'asaltoId', etiqueta: 'Asalto', tipo: 'select',
                opciones: asaltos.map((a) => ({ valor: a.id, texto: textoAsalto(a) })) },
              { nombre: 'juezId', etiqueta: 'Juez', tipo: 'select',
                opciones: jueces.map((j) => ({ valor: j.id, texto: j.nombre })) },
              { nombre: 'condenado', etiqueta: 'Condenado', tipo: 'checkbox' },
              { nombre: 'mesesCondena', etiqueta: 'Meses de condena', tipo: 'number' },
            ]}
            alEnviar={async (v) => {
              await api.post('/api/casos', {
                asaltoId: Number(v.asaltoId), juezId: Number(v.juezId),
                condenado: v.condenado, mesesCondena: Number(v.mesesCondena || 0),
              })
              recargarCasos()
            }} />
            {esAdmin && casoElegido &&(
              <Formulario titulo="Editar caso"
              campos={[
              { nombre: 'juezId', etiqueta: 'Juez', tipo: 'select',
                opciones: jueces.map((j) => ({ valor: j.id, texto: j.nombre })) },
              { nombre: 'condenado', etiqueta: 'Condenado', tipo: 'checkbox' },
              { nombre: 'mesesCondena', etiqueta: 'Meses de condena', tipo: 'number' },
            ]} 
              textoBoton="Guardar cambios"
              alEnviar={async (v) => {
              await api.put(`/api/casos/${casoElegido.id}`, {
                juezId: Number(v.juezId),
                condenado: v.condenado, mesesCondena: Number(v.mesesCondena || 0),
              })
                recargarCasos()
                setCasoElegido(null)
              }} />
          )}
          </>
        )}
      </div>
    </section>
  )
}
