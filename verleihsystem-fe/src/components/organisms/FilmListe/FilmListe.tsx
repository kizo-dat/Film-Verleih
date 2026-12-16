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
        <ul className="m-0 grid list-none grid-cols-[repeat(auto-fill,minmax(min(100%,16rem),1fr))] gap-5 p-0">
            {filme.map((film) => (
                <li key={film.id}>
                <FilmCard film={film} />
                </li>
            ))}
        </ul>
    )
}
