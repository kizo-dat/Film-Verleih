import { Navigate, Route, Routes } from 'react-router'
import { Header } from './components/organisms/Header'
import { Navbar } from './components/organisms/Navbar'
import { AusleihePage } from './components/pages/AusleihePage'
import { FilmePage } from './components/pages/FilmePage/FilmePage'
import { TestPage } from './components/pages/TestPage'

function App() {
  return (
    <div className="flex min-h-screen flex-col">
      <Header />

      <div className="flex-1 md:flex">
        <div className="bg-night py-4 md:w-56 md:shrink-0 md:py-10 [--kolibri-color-primary:white] [--kolibri-color-primary-variant:white]">
          <div className="md:sticky md:top-10">
            <Navbar />
          </div>
        </div>
        <div className="min-w-0 flex-1 px-4 py-8 md:px-16 md:py-12">
          <Routes>
            <Route path="/filme" element={<FilmePage />} />
            <Route path="/ausleihe" element={<AusleihePage />} />
            <Route path="/test" element={<TestPage />} />
            <Route path="*" element={<Navigate to="/filme" replace />} />
          </Routes>
        </div>
      </div>
    </div>
  )
}

export default App