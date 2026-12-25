import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'

// base './' so the built bundle works from any GitHub Pages sub-path.
export default defineConfig({
  plugins: [react()],
  base: './',
  server: {
    host: '0.0.0.0',
    port: 5173,
    strictPort: true,
    allowedHosts: true,
  },
  preview: { host: '0.0.0.0', port: 4173, allowedHosts: true },
  build: { outDir: 'dist', sourcemap: true },
})
