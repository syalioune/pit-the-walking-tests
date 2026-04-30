# Slides — The Walking Tests

Reveal-md deck for the **Walking Tests** PIT mutation testing quickie.
Two languages share the same theme:

- [`en.md`](en.md) — English deck (default)
- [`fr.md`](fr.md) — French deck
- [`theme.css`](theme.css) — shared "Survival Field Manual" theme
- [`reveal-md.json`](reveal-md.json) — global reveal-md options

## Run live

```sh
npm install            # one-time, pulls reveal-md
npm run en             # English deck on http://localhost:1948
npm run fr             # French deck
npm start              # both decks + a directory listing
```

> No Node? `npx reveal-md en.md --css theme.css --highlight-theme monokai`
> works without installing anything globally.

## Build static HTML

```sh
npm run build          # writes _site/en + _site/fr (self-contained)
```

Open `_site/en/en.html` (or `_site/fr/fr.html`) in any browser, host them
behind a static server, or drop the folder on GitHub Pages.

## Edit

- `---` between slides, `--` for vertical slides.
- Speaker notes go in a `Note:` block at the bottom of each slide.
- Slide-level attributes use `<!-- .slide: data-background-color="..." -->`.
- Element-level attributes use `<!-- .element: class="fragment" -->`.
