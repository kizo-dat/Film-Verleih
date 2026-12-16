import { useState } from 'react'
import { PageLayout } from '../templates/PageLayout'
import type { Iso8601 } from '@public-ui/components'
import { DateField } from '../atoms/DateField/DateField'

export function TestPage() {
    const [date, setDate] = useState<Iso8601>('2000-01-01')
    
  return (
    <PageLayout titel="Test">
      <div className="max-w-sm rounded-lg bg-white p-6">
        <p className="mt-0">Das ist der Datepicker-Test</p>
        <DateField initialValue={date} onValidDate={setDate} />
      </div>
      <p className="mt-4 text-[0.875rem] text-muted">Wert in der Parent-Komponente: {date}</p>
    </PageLayout>
  )
}