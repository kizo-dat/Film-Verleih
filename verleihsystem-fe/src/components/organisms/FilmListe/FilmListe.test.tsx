import { expect, test } from "vitest"
import type { Film } from "../../../types/film"
import { render, screen } from "@testing-library/react"
import { FilmListe } from "./FilmListe"

const FILME: Film[] = [
  { id: 1, titel: 'Metropolis', genre: 'Science-Fiction', erscheinungsjahr: 1927, regisseur: 'Fritz Lang', fsk: 6 },
  { id: 2, titel: 'Das Boot', genre: 'Kriegsfilm', erscheinungsjahr: 1981, regisseur: 'Wolfgang Petersen', fsk: 12 },
]

test('zeigt für jeden Film einen Eintrag', () => {
  render(<FilmListe filme={FILME} />)

  expect(screen.getAllByRole('listitem')).toHaveLength(2)
  expect(screen.getByText('Regie: Fritz Lang')).toBeInTheDocument()
  expect(screen.getByText('Regie: Wolfgang Petersen')).toBeInTheDocument()
})

test('zeigt einen Hinweis, wenn es keine Filme gibt', () => {
  render(<FilmListe filme={[]} />)

  expect(screen.getByText(/keine Filme/)).toBeInTheDocument()
  expect(screen.queryByRole('list')).not.toBeInTheDocument()
})