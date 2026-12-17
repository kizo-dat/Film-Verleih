import { QueryClient, QueryClientProvider } from '@tanstack/react-query'
import { render, screen } from '@testing-library/react'
import { MemoryRouter } from 'react-router'
import { expect, test, vi } from 'vitest'
import App from './App'
import { ladeFilme } from './api/filme'

vi.mock('./api/filme')

test.each([
  ['/filme', 'Alle Filme'],
  ['/ausleihe', 'Ausleihe'],
  ['/gibt-es-nicht', 'Alle Filme'],
])('zeigt unter %s die Seite "%s"', (pfad, titel) => {
  vi.mocked(ladeFilme).mockResolvedValue([])

  render(
    <QueryClientProvider client={new QueryClient()}>
      <MemoryRouter initialEntries={[pfad]}>
        <App />
      </MemoryRouter>
    </QueryClientProvider>,
  )

  expect(screen.getByRole('heading', { level: 2, name: titel })).toBeInTheDocument()
})
