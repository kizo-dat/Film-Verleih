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
      night: '#0c2b3d',
    },
  },
  // Lochreihe wie am Rand eines Filmstreifens
  rules: [
    [
      'perforation',
      {
        height: '2rem',
        background:
          "url(\"data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' width='32' height='32'%3E%3Crect x='8' y='10' width='16' height='12' rx='3' fill='%23f2f5f6'/%3E%3C/svg%3E\") repeat-x center",
      },
    ],
  ],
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
