import type { Meta, StoryObj } from "@storybook/react-vite";
import { dasBoot, metropolis } from "../../../test/mockFilme";
import { FilmListe } from "./FilmListe";

const meta = {
    component: FilmListe,
    args: { filme: [metropolis, dasBoot] },
    argTypes: {
        filme: { control: 'object' },
    },
} satisfies Meta<typeof FilmListe>

export default meta;

type Story = StoryObj<typeof meta>;

export const Standard: Story = {}

export const Leer: Story = { args: { filme: [] } }
