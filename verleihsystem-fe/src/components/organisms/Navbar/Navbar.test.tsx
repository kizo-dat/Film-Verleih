import { act, render } from '@testing-library/react'
import { MemoryRouter } from 'react-router'
import { expect, test } from 'vitest'
import { Navbar } from './Navbar'

type Link = { _label: string; _active: boolean; _on: { onClick: (event: MouseEvent) => void } }

const LINKS = [
  { path: '/filme', titel: 'Filme' },
  { path: '/ausleihe', titel: 'Ausleihe' },
]

test('wechselt beim Klick die Seite', () => {
  const { container } = render(
    <MemoryRouter initialEntries={['/filme']}>
      <Navbar links={LINKS} />
    </MemoryRouter>,
  )
  const nav = container.querySelector('kol-nav') as HTMLElement & { _links: Link[] }
  const aktiv = () => nav._links.filter((link) => link._active).map((link) => link._label)
  expect(aktiv()).toEqual(['Filme'])

  act(() => nav._links[1]._on.onClick(new MouseEvent('click')))

  expect(aktiv()).toEqual(['Ausleihe'])
})
