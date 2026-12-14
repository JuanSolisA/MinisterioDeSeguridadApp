// Tabla genérica: columnas = [{ titulo, valor: (fila) => ... }]
export default function Tabla({ columnas, filas, alElegir, elegida }) {
  if (!filas.length) return <p className="vacio">No hay datos cargados.</p>
  return (
    <table>
      <thead>
        <tr>{columnas.map((c) => <th key={c.titulo}>{c.titulo}</th>)}</tr>
      </thead>
      <tbody>
        {filas.map((fila) => (
          <tr key={fila.id}
              onClick={alElegir ? () => alElegir(fila) : undefined}
              className={(alElegir ? 'clickeable ' : '') + (elegida?.id === fila.id ? 'elegida' : '')}>
            {columnas.map((c) => <td key={c.titulo}>{c.valor(fila)}</td>)}
          </tr>
        ))}
      </tbody>
    </table>
  )
}
