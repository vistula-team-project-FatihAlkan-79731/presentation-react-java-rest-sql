import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'

export default defineConfig({
  plugins: [react()],
  server: {
    // During development "/api/..." is forwarded to the Spring Boot backend
    proxy: { '/api': 'http://localhost:8080' }
  },
  build: {
    // The production build is served by Spring Boot itself
    outDir: '../backend/src/main/resources/static',
    emptyOutDir: true
  },
  test: {
    environment: 'jsdom',
    setupFiles: './src/test/setup.js'
  }
})
