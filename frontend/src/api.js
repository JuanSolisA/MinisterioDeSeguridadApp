// Dirección del backend: se toma del archivo .env (VITE_API_URL)
const API_URL = import.meta.env.VITE_API_URL || 'http://localhost:8080'

let credenciales = sessionStorage.getItem('credenciales')

export function guardarCredenciales(usuario, password) {
  credenciales = btoa(`${usuario}:${password}`)
  sessionStorage.setItem('credenciales', credenciales)
}

export function borrarCredenciales() {
  credenciales = null
  sessionStorage.removeItem('credenciales')
}

export function hayCredenciales() {
  return credenciales != null
}

// Hace un pedido al backend mandando usuario y contraseña (HTTP Basic)
async function pedir(metodo, ruta, cuerpo) {
  const respuesta = await fetch(API_URL + ruta, {
    method: metodo,
    headers: {
      'Content-Type': 'application/json',
      ...(credenciales && { Authorization: `Basic ${credenciales}` }),
    },
    body: cuerpo ? JSON.stringify(cuerpo) : undefined,
  })
  if (respuesta.status === 401) throw new Error('Usuario o contraseña incorrectos')
  if (respuesta.status === 403) throw new Error('No tenés permiso para esto')
  const datos = await respuesta.json().catch(() => null)
  if (!respuesta.ok) throw new Error(datos?.error || `Error ${respuesta.status}`)
  return datos
}

export const api = {
  get: (ruta) => pedir('GET', ruta),
  post: (ruta, cuerpo) => pedir('POST', ruta, cuerpo),
}
