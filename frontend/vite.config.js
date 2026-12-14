import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'

// host: true -> el servidor de desarrollo escucha en la red, no solo en localhost
export default defineConfig({
  plugins: [react()],
  server: { host: true, port: 5173 },
  preview: { host: true, port: 5173 },
})
