import { useState } from 'react'
import { KolInputDate } from '@public-ui/react'
import type { Iso8601 } from '@public-ui/components'

// Nur vierstellige Jahre zulassen: Beim Tippen von "2024" meldet der Browser
// sonst schon 0002, 0020 und 0202 als gültige Daten.
const MIN_DATE: Iso8601 = '1000-01-01'
const MAX_DATE: Iso8601 = '9999-12-31'

type DateFieldProps = {
  initialValue: Iso8601 | null
  onValidDate: (date: Iso8601) => void
}

export function DateField({ initialValue, onValidDate }: DateFieldProps) {
  // KolInputDate setzt _value bei jedem Rendern neu. Deshalb muss hier immer der
  // aktuelle Feldinhalt stehen, sonst springt das Feld auf den Initialwert zurück.
  const [value, setValue] = useState<Iso8601 | null>(initialValue)
  const [hasError, setHasError] = useState(false)

  const handleInput = (event: Event) => {
    const input = event.target as HTMLInputElement
    // null statt undefined, sonst löscht KoliBri eine unvollständige Eingabe
    const newValue = input.value === '' ? null : (input.value as Iso8601)
    setValue(newValue)

    if (input.validity.valid) {
      setHasError(false)
      if (newValue !== null) {
        onValidDate(newValue)
      }
    }
  }

  const handleBlur = (event: Event) => {
    const input = event.target as HTMLInputElement
    setHasError(!input.validity.valid)
  }

  return (
    <KolInputDate
      _value={value}
      _label="Wähle ein gültiges Datum"
      _name="date"
      _type="date"
      _min={MIN_DATE}
      _max={MAX_DATE}
      _touched={hasError}
      _msg={
        hasError
          ? {
              _type: 'error',
              _description: 'Gib ein gültiges Datum ein.',
            }
          : undefined
      }
      _on={{
        onInput: handleInput,
        onBlur: handleBlur,
      }}
    />
  )
}
