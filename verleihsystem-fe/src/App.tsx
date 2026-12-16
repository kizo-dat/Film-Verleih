import { useState } from 'react'
import type { Iso8601 } from '@public-ui/components'
import { DateField } from './DateField'
import './App.css'

function App() {
  const [date, setDate] = useState<Iso8601>('2000-01-01')

  return (
    <main className="page">
      <section className="welcome" aria-labelledby="page-title">
        <p className="eyebrow">KoliBri Design Library</p>
        <h1 id="page-title">Hello, world!</h1>
        <p className="description">
          Ein kleiner Test
        </p>
        <div className="date-field">
          <DateField initialValue={date} onValidDate={setDate} />
        </div>
        <p className="saved-date">Wert in der Parent-Komponente: {date}</p>
      </section>
    </main>
  )
}

export default App
