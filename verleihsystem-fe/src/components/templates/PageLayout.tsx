import type { ReactNode } from 'react'

type PageLayoutProps = {
  titel: string
  children: ReactNode
}

export function PageLayout({ titel, children }: PageLayoutProps) {
  return (
    <main>
      <h2 className="mt-0 mb-6 text-3xl leading-tight tracking-[-0.02em]">{titel}</h2>
      {children}
    </main>
  )
}