import { useState } from 'react'
import { KolInputDate } from '@public-ui/react'
import type { Iso8601 } from '@public-ui/components'

type DateFieldProps = {
  initialValue: Iso8601 | null
  error?: string
  onChange: (date: Iso8601 | null) => void
}

export function DateField({ initialValue, error, onChange }: DateFieldProps) {
  const [value, setValue] = useState<Iso8601 | null>(initialValue)
  const [isInvalid, setIsInvalid] = useState(false)
  const [showError, setShowError] = useState(false)

  const handleInput = (event: Event) => {
    const input = event.target as HTMLInputElement
    // null statt undefined, sonst löscht KoliBri eine unvollständige Eingabe
    const newValue = input.value === '' ? null : (input.value as Iso8601)
    setValue(newValue)
    setShowError(false)
    onChange(newValue)
  }

  const handleBlur = (event: Event) => {
    const input = event.target as HTMLInputElement
    setIsInvalid(!input.validity.valid)
    setShowError(true)
  }

  const message = isInvalid ? 'Gib ein gültiges Datum ein.' : error
  const hasError = showError && message !== undefined

  return (
    <KolInputDate
      _value={value}
      _label="Wähle ein gültiges Datum"
      _name="date"
      _type="date"
      _touched={hasError}
      _msg={hasError ? { _type: 'error', _description: message } : undefined}
      _on={{
        onInput: handleInput,
        onBlur: handleBlur,
      }}
    />
  )
}