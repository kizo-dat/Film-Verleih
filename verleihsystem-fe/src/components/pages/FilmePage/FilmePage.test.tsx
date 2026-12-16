import { QueryClient, QueryClientProvider } from '@tanstack/react-query'
import { render, screen } from '@testing-library/react'
import { expect, test, vi } from 'vitest'
import { ladeFilme } from '../../../api/filme'
import { FilmePage } from './FilmePage'

vi.mock('../../../api/filme')

function zeigeFilmePage() {
  const queryClient = new QueryClient({
    defaultOptions: { queries: { retry: false } },
  })

  render(
    <QueryClientProvider client={queryClient}>
      <FilmePage />
    </QueryClientProvider>,
  )
}

test('zeigt erst den Ladehinweis und dann die Filme', async () => {
  vi.mocked(ladeFilme).mockResolvedValue([
    { id: 1, titel: 'Metropolis', genre: 'Science-Fiction', erscheinungsjahr: 1927, regisseur: 'Fritz Lang', fsk: 6 },
  ])

  zeigeFilmePage()

  expect(screen.getByText('Filme werden geladen …')).toBeInTheDocument()
  expect(await screen.findByText('Regie: Fritz Lang')).toBeInTheDocument()
  expect(screen.queryByText('Filme werden geladen …')).not.toBeInTheDocument()
})

test('zeigt eine Fehlermeldung, wenn das Laden fehlschlägt', async () => {
  vi.mocked(ladeFilme).mockRejectedValue(new Error('Backend nicht erreichbar'))

  zeigeFilmePage()

  expect(await screen.findByText('Die Filme konnten nicht geladen werden.')).toBeInTheDocument()
})
