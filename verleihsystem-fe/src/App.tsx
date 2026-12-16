import { Navigate, Route, Routes } from 'react-router'
import { Navbar } from './components/organisms/Navbar'
import { AusleihePage } from './components/pages/AusleihePage'
import { FilmePage } from './components/pages/FilmePage/FilmePage'
import { TestPage } from './components/pages/TestPage'

function App() {
  return (
    <div className="min-h-screen md:flex">
      <div className="bg-white p-4 md:w-56">
        <Navbar />
      </div>
      <div className="flex-1">
        <Routes>
          <Route path="/filme" element={<FilmePage />} />
          <Route path="/ausleihe" element={<AusleihePage />} />
          <Route path="/test" element={<TestPage />} />
          <Route path="*" element={<Navigate to="/filme" replace />} />
        </Routes>
      </div>
    </div>
  )
}

export default App