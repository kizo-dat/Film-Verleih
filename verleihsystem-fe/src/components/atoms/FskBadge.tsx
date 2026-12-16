import { KolBadge } from '@public-ui/react'

const FSK_FARBEN: Record<number, string> = {
  0: '#e0e0e0',
  6: '#ffe842',
  12: '#1b7a36',
  16: '#0a5fa5',
  18: '#c5161d',
}

const UNBEKANNT = '#595959'

type FskBadgeProps = {
  fsk: number
}

export function FskBadge({ fsk }: FskBadgeProps) {
  return (
    <KolBadge
      _label={`FSK ${fsk}`}
      _color={FSK_FARBEN[fsk] ?? UNBEKANNT}
      className="inline-block"
    />
  )
}