import type { Meta, StoryObj } from '@storybook/react-vite'
import { MemoryRouter } from 'react-router'
import { Navbar } from './Navbar'

const meta = {
  component: Navbar,
  args: {
    links: [
      { path: '/filme', titel: 'Filme' },
      { path: '/ausleihe', titel: 'Ausleihe' },
    ],
  },
  decorators: [
    (Story) => (
      <MemoryRouter initialEntries={['/filme']}>
        <div className="max-w-56 bg-night py-4 [--kolibri-color-primary:white] [--kolibri-color-primary-variant:white]">
          <Story />
        </div>
      </MemoryRouter>
    ),
  ],
} satisfies Meta<typeof Navbar>

export default meta

type Story = StoryObj<typeof meta>

export const Standard: Story = {}
