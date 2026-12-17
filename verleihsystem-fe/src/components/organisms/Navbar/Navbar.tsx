import { setCurrentLocation } from "@public-ui/components"
import { KolNav } from "@public-ui/react"
import { useEffect } from "react"
import { useLocation, useNavigate } from "react-router"

type NavbarProps = {
  links: { path: string; titel: string }[]
}

export function Navbar({ links }: NavbarProps) {
  const navigate = useNavigate()
  const { pathname } = useLocation()

  useEffect(() => {
    setCurrentLocation(pathname)
  }, [pathname])

  const routeLinks = links.map(({ path, titel }) => ({
    _label: titel,
    _href: path,
    _active: pathname === path,
    _on: {
      onClick: (event: MouseEvent) => {
        if (event.metaKey || event.ctrlKey || event.shiftKey) {
          return
        }
        event.preventDefault()
        navigate(path)
      },
    },
  }))

  return <KolNav _label="Hauptnavigation" _links={routeLinks} />
}