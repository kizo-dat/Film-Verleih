import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import { register } from '@public-ui/components'
import { defineCustomElements } from '@public-ui/components/loader'
import { DEFAULT } from '@public-ui/theme-default'
import './index.css'
import App from './App.tsx'
import { QueryClient, QueryClientProvider } from '@tanstack/react-query'

const rootElement = document.getElementById('root');

if (!rootElement) {
  throw new Error('The root element was not found.');
}

const queryClient = new QueryClient();

// 'development' turns on KoliBri's console warnings (e.g. "The value is ignored.")
await register(DEFAULT, defineCustomElements, { environment: 'development' })

createRoot(rootElement).render(
  <StrictMode>
    <QueryClientProvider client={queryClient}>
      <App />
    </QueryClientProvider>
  </StrictMode>,
)
