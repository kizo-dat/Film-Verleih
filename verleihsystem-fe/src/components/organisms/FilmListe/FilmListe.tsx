import type { Film } from "../../../types/film"
import { FilmCard } from "../../molecules/FilmCard/FilmCard"

type FilmListeProps = {
  filme: Film[]
}

export function FilmListe({ filme }: FilmListeProps) {
    if (filme.length === 0) {
        return <p>Aktuell haben wir keine Filme in unserem Sortiment.</p>
    }

    return (
        <ul className="mt-4 mb-0 grid list-none gap-4 p-0">
            {filme.map((film) => (
                <li key={film.id}>
                <FilmCard film={film} />
                </li>
            ))}
        </ul>
    )
}
