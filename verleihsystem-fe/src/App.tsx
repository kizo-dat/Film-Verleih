import { useState } from 'react'
import type { Iso8601 } from '@public-ui/components'
import { DateField } from './DateField'
import './App.css'
import { useFilme } from './hooks/useFilme'

function App() {
  const [date, setDate] = useState<Iso8601>('2000-01-01')
  const { data: filme, isPending, isError } = useFilme()

  if (isPending) {
    return <p>Filme werden geladen …</p>
  }

  if (isError) {
    return <p>Die Filme konnten nicht geladen werden.</p>
  }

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
      <section className="filme" aria-labelledby="filme-title">
        <h2 id="filme-title">Filme</h2>
        <ul className="film-list">
          {filme?.map((film) => (
            <li key={film.id}>
              <strong>{film.titel}</strong> ({film.erscheinungsjahr}) – {film.genre}
            </li>
          ))}
        </ul>
      </section>
    </main>
  )
}

export default App
