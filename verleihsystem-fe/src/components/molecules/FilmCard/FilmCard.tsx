import { KolCard } from "@public-ui/react"
import type { Film } from "../../../types/film"
import { FskBadge } from "../../atoms/FskBadge/FskBadge"

type FilmCardProps = {
  film: Film
}

export function FilmCard({ film }: FilmCardProps) {
  return (
    <KolCard _label={film.titel} _level={3} className="h-full">
        <p className="mt-0 mb-3 text-muted">
            {film.genre} · {film.erscheinungsjahr}
        </p>
        <p className="mt-0 mb-3">Regie: {film.regisseur}</p>
        <FskBadge fsk={film.fsk} />
    </KolCard>
  )
}