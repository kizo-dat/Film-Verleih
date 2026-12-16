import { setCurrentLocation } from "@public-ui/components"
import { KolNav } from "@public-ui/react"
import { useEffect } from "react"
import { useLocation, useNavigate } from "react-router"

const LINKS = [
  { ziel: '/filme', text: 'Filme' },
  { ziel: '/ausleihe', text: 'Ausleihe' },
  { ziel: '/test', text: 'Test' },
]

export function Navbar() {
  const navigate = useNavigate()
  const { pathname } = useLocation()

  useEffect(() => {
    setCurrentLocation(pathname)
  }, [pathname])

  const links = LINKS.map(({ ziel, text }) => ({
    _label: text,
    _href: ziel,
    _active: pathname === ziel,
    _on: {
      onClick: (event: MouseEvent) => {
        if (event.metaKey || event.ctrlKey || event.shiftKey) {
          return
        }
        event.preventDefault()
        navigate(ziel)
      },
    },
  }))

  return <KolNav _label="Hauptnavigation" _links={links} />
}