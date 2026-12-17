import type { Meta, StoryObj } from '@storybook/react-vite'
import { QueryClient, QueryClientProvider } from '@tanstack/react-query'
import { mocked } from 'storybook/test'
import { ladeFilme } from '../../../api/filme'
import { dasBoot, metropolis } from '../../../test/mockFilme'
import { FilmePage } from './FilmePage'

const meta = {
  component: FilmePage,
  parameters: {
    docs: { story: { inline: false, height: '320px' } },
  },
  decorators: [
    (Story) => {
      const queryClient = new QueryClient({
        defaultOptions: { queries: { retry: false } },
      })

      return (
        <QueryClientProvider client={queryClient}>
          <Story />
        </QueryClientProvider>
      )
    },
  ],
} satisfies Meta<typeof FilmePage>

export default meta

type Story = StoryObj<typeof meta>

export const Geladen: Story = {
  beforeEach: () => {
    mocked(ladeFilme).mockResolvedValue([metropolis, dasBoot])
  },
}

export const Laedt: Story = {
  beforeEach: () => {
    mocked(ladeFilme).mockReturnValue(new Promise(() => {}))
  },
}

export const Fehler: Story = {
  beforeEach: () => {
    mocked(ladeFilme).mockRejectedValue(new Error('Backend nicht erreichbar'))
  },
}
