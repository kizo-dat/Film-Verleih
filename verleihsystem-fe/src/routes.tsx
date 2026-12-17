import { AusleihePage } from "./components/pages/AusleihePage";
import { FilmePage } from "./components/pages/FilmePage/FilmePage";
import { TestPage } from "./components/pages/TestPage";

export const ROUTES = [
  { path: '/filme', titel: 'Filme', page: <FilmePage /> },
  { path: '/ausleihe', titel: 'Ausleihe', page: <AusleihePage /> },
  { path: '/test', titel: 'Test', page: <TestPage /> },
]
