import axios from 'axios'
import { expect, test, vi } from 'vitest'
import { ladeFilme } from './filme'

vi.mock('axios')

test('lädt die Filme vom Backend', async () => {
  const filme = [
    { id: 1, titel: 'Metropolis', genre: 'Science-Fiction', erscheinungsjahr: 1927, regisseur: 'Fritz Lang', fsk: 6 },
  ]
  vi.mocked(axios.get).mockResolvedValue({ data: filme })

  await expect(ladeFilme()).resolves.toEqual(filme)
  expect(axios.get).toHaveBeenCalledWith('/api/filme')
})