// Dirección del backend: se toma del archivo .env (VITE_API_URL)
const API_URL = import.meta.env.VITE_API_URL || 'http://localhost:8080'

// JWT que devuelve el back al loguearse. Se guarda el token, nunca la contraseña.
// sessionStorage: se borra solo al cerrar la pestaña.
let token = sessionStorage.getItem('token')

export function guardarToken(nuevo) {
  token = nuevo
  sessionStorage.setItem('token', nuevo)
}

export function borrarToken() {
  token = null
  sessionStorage.removeItem('token')
}

export function hayToken() {
  return token != null
}

// Hace un pedido al backend mandando el token (header Authorization: Bearer ...)
async function pedir(metodo, ruta, cuerpo) {
  const respuesta = await fetch(API_URL + ruta, {
    method: metodo,
    headers: {
      'Content-Type': 'application/json',
      ...(token && { Authorization: `Bearer ${token}` }),
    },
    body: cuerpo ? JSON.stringify(cuerpo) : undefined,
  })
  const datos = await respuesta.json().catch(() => null)
  // 401 fuera del login = el token venció o no es válido: se cierra la sesión y se vuelve al login
  if (respuesta.status === 401 && ruta !== '/api/login') {
    borrarToken()
    window.location.replace('/login')
    throw new Error('La sesión venció, volvé a ingresar')
  }
  if (respuesta.status === 403) throw new Error('No tenés permiso para esto')
  if (!respuesta.ok) throw new Error(datos?.error || `Error ${respuesta.status}`)
  return datos
}

export const api = {
  get: (ruta) => pedir('GET', ruta),
  post: (ruta, cuerpo) => pedir('POST', ruta, cuerpo),
  put: (ruta, cuerpo) => pedir('PUT', ruta, cuerpo),
}

// Login: manda usuario y contraseña una sola vez y guarda el token que devuelve el back
export async function ingresar(nombreUsuario, password) {
  const datos = await pedir('POST', '/api/login', { nombreUsuario, password })
  guardarToken(datos.token)
  return { nombreUsuario: datos.nombreUsuario, rol: datos.rol }
}
