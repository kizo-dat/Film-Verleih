import type { Preview } from '@storybook/react-vite'
import { register } from '@public-ui/components'
import { defineCustomElements } from '@public-ui/components/loader'
import { DEFAULT } from '@public-ui/theme-default'
import { sb } from 'storybook/test'
import 'virtual:uno.css'

await register(DEFAULT, defineCustomElements, { environment: 'development' })

sb.mock(import('../src/api/filme.ts'))

const preview: Preview = {
  tags: ['autodocs'],
}

export default preview