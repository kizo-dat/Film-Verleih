import type { ReactNode } from 'react'

type PageLayoutProps = {
  titel: string
  children: ReactNode
}

export function PageLayout({ titel, children }: PageLayoutProps) {
  return (
    <main className="grid min-h-screen justify-items-center p-8">
      <div className="w-full max-w-xl border border-solid border-line rounded-xl bg-white p-[clamp(2rem,6vw,4rem)] shadow-[0_0.75rem_2.5rem_rgb(0_35_58/8%)]">
        <h1 className="mt-0 mb-8 text-[clamp(2rem,6vw,3rem)] leading-[1.15]">{titel}</h1>
        {children}
      </div>
    </main>
  )
}