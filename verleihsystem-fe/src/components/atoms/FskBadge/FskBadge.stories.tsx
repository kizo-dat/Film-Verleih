import type { Meta, StoryObj } from '@storybook/react-vite'
import { FskBadge } from './FskBadge'

const meta = {
  component: FskBadge,
  args: { fsk: 12 },
  argTypes: {
    fsk: { control: 'select', options: [0, 6, 12, 16, 18] },
  },
} satisfies Meta<typeof FskBadge>

export default meta

type Story = StoryObj<typeof meta>

export const AlleFreigaben: Story = {
  render: () => (
    <div className="flex gap-2">
      {[0, 6, 12, 16, 18].map((fsk) => (
        <FskBadge key={fsk} fsk={fsk} />
      ))}
    </div>
  ),
}

export const Fsk0: Story = { args: { fsk: 0 } }
export const Fsk6: Story = { args: { fsk: 6 } }
export const Fsk12: Story = { args: { fsk: 12 } }
export const Fsk16: Story = { args: { fsk: 16 } }
export const Fsk18: Story = { args: { fsk: 18 } }
export const Unbekannt: Story = { args: { fsk: 99 } }
