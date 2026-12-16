import { render } from '@testing-library/react'
import { expect, test } from 'vitest'
import { FskBadge } from './FskBadge'

test.each([
  [0, '#e0e0e0'],
  [6, '#ffe842'],
  [12, '#1b7a36'],
  [16, '#0a5fa5'],
  [18, '#c5161d'],
])('zeigt FSK %i in der Farbe %s', (fsk, farbe) => {
  const { container } = render(<FskBadge fsk={fsk} />)
  const badge = container.querySelector('kol-badge')

  expect(badge).toHaveAttribute('_label', `FSK ${fsk}`)
  expect(badge).toHaveAttribute('_color', farbe)
})

test('zeigt eine unbekannte Freigabe in Grau', () => {
  const { container } = render(<FskBadge fsk={99} />)

  expect(container.querySelector('kol-badge')).toHaveAttribute('_color', '#595959')
})