import { useState } from 'react'

// Formulario genérico. campos = [{ nombre, etiqueta, tipo, opciones }]
// tipo puede ser 'text', 'number', 'date', 'checkbox' o 'select' (con opciones [{valor, texto}])
export default function Formulario({ titulo, campos, alEnviar, textoBoton = 'Guardar' }) {
  const vacio = Object.fromEntries(campos.map((c) => [c.nombre, c.tipo === 'checkbox' ? false : '']))
  const [valores, setValores] = useState(vacio)
  const [error, setError] = useState('')

  function cambiar(campo, evento) {
    const valor = campo.tipo === 'checkbox' ? evento.target.checked : evento.target.value
    setValores({ ...valores, [campo.nombre]: valor })
  }

  async function enviar(evento) {
    evento.preventDefault()
    setError('')
    try {
      await alEnviar(valores)
      setValores(vacio)
    } catch (e) {
      setError(e.message)
    }
  }

  return (
    <form onSubmit={enviar}>
      <h3>{titulo}</h3>
      {campos.map((c) => (
        <label key={c.nombre} className={c.tipo === 'checkbox' ? 'check' : ''}>
          {c.etiqueta}
          {c.tipo === 'select' ? (
            <select value={valores[c.nombre]} onChange={(e) => cambiar(c, e)}>
              <option value="">{c.opcional ? '(ninguna)' : 'Elegir...'}</option>
              {c.opciones.map((o) => <option key={o.valor} value={o.valor}>{o.texto}</option>)}
            </select>
          ) : c.tipo === 'checkbox' ? (
            <input type="checkbox" checked={valores[c.nombre]} onChange={(e) => cambiar(c, e)} />
          ) : (
            <input type={c.tipo || 'text'} value={valores[c.nombre]} onChange={(e) => cambiar(c, e)} />
          )}
        </label>
      ))}
      <button type="submit">{textoBoton}</button>
      {error && <p className="error">{error}</p>}
    </form>
  )
}
