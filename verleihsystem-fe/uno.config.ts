import { defineConfig, presetWind3 } from 'unocss'

export default defineConfig({
  presets: [presetWind3()],
  theme: {
    colors: {
      primary: '#005a8f',
      ink: '#202020',
      muted: '#46545b',
      line: '#d5dce0',
      page: '#f2f5f6',
    },
  },
  // Globale Grundlagen, die sich nicht als Klasse an einem Element ausdrücken lassen
  preflights: [
    {
      getCSS: ({ theme }) => `
        :root {
          font-family: Verdana, Arial, sans-serif;
          font-synthesis: none;
          text-rendering: optimizeLegibility;
          -webkit-font-smoothing: antialiased;
          -moz-osx-font-smoothing: grayscale;
          color: ${theme.colors?.ink};
          background: ${theme.colors?.page};
        }

        * {
          box-sizing: border-box;
        }

        body {
          min-width: 320px;
          min-height: 100vh;
          margin: 0;
        }
      `,
    },
  ],
})
