import { render, screen } from '@testing-library/react'
import { expect, test } from 'vitest'
import type { Film } from '../../../types/film'
import { FilmCard } from './FilmCard'

const film: Film = {
  id: 1,
  titel: 'Metropolis',
  genre: 'Science-Fiction',
  erscheinungsjahr: 1927,
  regisseur: 'Fritz Lang',
  fsk: 6,
}

test('zeigt alle Angaben zum Film', () => {
  const { container } = render(<FilmCard film={film} />)

  expect(container.querySelector('kol-card')).toHaveAttribute('_label', 'Metropolis')
  expect(screen.getByText('Science-Fiction · 1927')).toBeInTheDocument()
  expect(screen.getByText('Regie: Fritz Lang')).toBeInTheDocument()
  expect(container.querySelector('kol-badge')).toHaveAttribute('_label', 'FSK 6')
})