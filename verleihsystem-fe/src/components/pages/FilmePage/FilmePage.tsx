import { useFilme } from "../../../hooks/useFilme";
import { FilmListe } from "../../organisms/FilmListe/FilmListe";
import { PageLayout } from "../../templates/PageLayout";

export function FilmePage() {
  const { data: filme, isPending, isError } = useFilme();

  return (
    <PageLayout titel="Olegs Filmverleih">
      <section aria-labelledby="filme-title">
        <h2 id="filme-title">Liste aller Filme im Sortiment</h2>
            {isPending && <p>Filme werden geladen …</p>}
            {isError && <p>Die Filme konnten nicht geladen werden.</p>}
            {filme && <FilmListe filme={filme} />}
      </section>
    </PageLayout>
  )
}