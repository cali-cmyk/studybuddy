import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'

export default defineConfig({
  plugins: [vue()],
  // Anfragen an /api gehen an das Spring-Boot-Backend, dadurch ist kein CORS nötig
  server: { proxy: { '/api': 'http://localhost:8080' } }
})
