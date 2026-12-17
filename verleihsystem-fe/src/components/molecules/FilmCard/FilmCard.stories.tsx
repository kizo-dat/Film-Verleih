import type { Meta, StoryObj } from '@storybook/react-vite'
import { metropolis } from "../../../test/mockFilme"
import { FilmCard } from './FilmCard'

const meta = {
  component: FilmCard,
  args: { film: metropolis },
  argTypes: {
    film: { control: 'object' },
  },
} satisfies Meta<typeof FilmCard>

export default meta

type Story = StoryObj<typeof meta>

export const Standard: Story = {}

export const LangeTexte: Story = {
  args: {
    film: {
      ...metropolis,
      titel: 'Die unglaubliche Reise in einem verrückten Flugzeug und zurück',
      regisseur: 'Florian Henckel von Donnersmarck',
    },
  },
}
