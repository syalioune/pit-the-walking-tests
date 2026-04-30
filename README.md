# The Walking Tests
*Green, Numerous, and Completely Brain-Dead*

[![CI](https://github.com/syalioune/pit-the-walking-tests/actions/workflows/ci.yml/badge.svg)](https://github.com/syalioune/pit-the-walking-tests/actions/workflows/ci.yml)
[![Pages](https://github.com/syalioune/pit-the-walking-tests/actions/workflows/pages.yml/badge.svg)](https://github.com/syalioune/pit-the-walking-tests/actions/workflows/pages.yml)

A 30-minute conference quickie on **PIT mutation testing** in Java. Companion repo with
both the slide deck and the live-demo code.

> *They pass. They cover. They verify nothing.*

**Live links** (once Pages is enabled):

- 🇬🇧 [English deck](https://syalioune.github.io/pit-the-walking-tests/)
- 🇫🇷 [French deck](https://syalioune.github.io/pit-the-walking-tests/fr/)
- 📊 [JaCoCo coverage report](https://syalioune.github.io/pit-the-walking-tests/jacoco/)
- 🧟 [PIT mutation report](https://syalioune.github.io/pit-the-walking-tests/pit/)

## Layout

- [`slides/`](slides/) — reveal-md deck. Two languages: [`en.md`](slides/en.md) and [`fr.md`](slides/fr.md), shared [`theme.css`](slides/theme.css).
- [`code/`](code/) — Maven project: one `DiscountCalculator` SUT, four progressively-revealing test classes, and a Mockito ambush.

## Run the slides

```sh
cd slides
npm install         # one-time, pulls reveal-md
npm run en          # English deck → http://localhost:1948
npm run fr          # French deck
```

No Node? `npx reveal-md slides/en.md --css slides/theme.css` works too.
See [`slides/README.md`](slides/README.md) for static-build instructions.

## Run the code

```sh
cd code

# Plain test run — green bar (lies)
mvn test

# Coverage report (JaCoCo) — target/site/jacoco/index.html
mvn verify

# Mutation testing — full suite
mvn -Ppit verify

# Mutation testing — scoped to a single act of the talk
mvn -Ppit-walking verify    # Act 4 "before"
mvn -Ppit-robust  verify    # Act 4 "after"
mvn -Ppit-mockito verify    # Act 5 — Mockito ambush
mvn -Ppit-aislop  verify    # Act 6 — AI-slop tests

xdg-open code/target/pit-reports/index.html  # the survivor map
```

See [`code/README.md`](code/README.md) for the full demo cheat-sheet.

## Continuous integration

Two workflows live under [`.github/workflows/`](.github/workflows/):

- [`ci.yml`](.github/workflows/ci.yml) — on every push and PR: `mvn compile`,
  unit tests, JaCoCo coverage, and a full PIT mutation run. Surefire, JaCoCo,
  and PIT HTML reports are uploaded as workflow artifacts (14-day retention).
- [`pages.yml`](.github/workflows/pages.yml) — on every push to `main`: builds
  both `reveal-md` decks and the JaCoCo + PIT reports, assembles them into a
  single static site, and deploys to GitHub Pages.

To enable Pages on a fresh clone of the repo:

> Settings → Pages → **Source: GitHub Actions**

The first push to `main` will then publish the site at
`https://syalioune.github.io/pit-the-walking-tests/`.

## License

This repository is dual-licensed.

- **Code** — everything under [`code/`](code/) (the Maven project, tests,
  build config) is licensed under the [Apache License 2.0](LICENSE).
  Use it freely in commercial or non-commercial software, with or without
  modification, provided you retain the notice.
- **Slides & prose** — everything under [`slides/`](slides/) (the reveal-md
  decks `en.md` / `fr.md`, `theme.css`, `favicon.svg`, and any embedded
  images) is licensed under
  [Creative Commons Attribution-NonCommercial 4.0 International (CC BY-NC 4.0)](slides/LICENSE).
  You may share or adapt the material with attribution, but not for
  commercial use (paid training, sponsored workshops, etc.) without
  explicit permission.

Third-party trademarks (PIT, JUnit, Mockito, AssertJ, JaCoCo, etc.) belong
to their respective owners and are used here for descriptive purposes only.
