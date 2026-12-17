import { useState } from 'react'
import type { Iso8601 } from '@public-ui/components'
import { PageLayout } from '../templates/PageLayout'
import { DateField } from '../atoms/DateField/DateField'

const VON = '2000-01-01'
const BIS = '2026-12-31'
const STICHTAG = '2026-12-24'

function liegtZwischen(datum: Iso8601, von: Iso8601, bis: Iso8601) {
    return von <= datum && datum <= bis
}

function liegtVor(datum: Iso8601, grenze: Iso8601) {
  return datum < grenze
}

function pruefeDatum(datum: Iso8601 | null): string | undefined {
  if (datum === null) {
    return undefined
  }
  if (!liegtZwischen(datum, VON, BIS)) {
    return 'Das Datum muss zwischen dem 01.01.2000 und dem 31.12.2026 liegen.'
  }
  if (!liegtVor(datum, STICHTAG)) {
    return 'Das Datum muss vor dem 24.12.2026 liegen.'
  }
  return undefined
}

export function TestPage() {
  const [date, setDate] = useState<Iso8601 | null>('2000-01-01')
  const error = pruefeDatum(date)

  return (
    <PageLayout titel="Test">
      <div className="max-w-sm rounded-lg bg-white p-6">
        <p className="mt-0">Das ist der Datepicker-Test</p>
        <DateField initialValue={date} error={error} onChange={setDate} />
      </div>
      <p className="mt-4 text-[0.875rem] text-muted">Wert in der Parent-Komponente: {date ?? 'kein Datum'}</p>
    </PageLayout>
  )
}