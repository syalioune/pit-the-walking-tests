---
title: "The Walking Tests — PIT Mutation Testing"
separator: ^\r?\n---\r?\n$
verticalSeparator: ^\r?\n--\r?\n$
revealOptions:
    transition: fade
    backgroundTransition: fade
    hash: true
    controls: true
    progress: true
    slideNumber: c/t
---

<!-- .slide: class="title" data-background-color="#0b0e0a" -->

<p class="quarantine">⚠ Quarantine Zone ⚠</p>

# The <span class="blood">Walking</span> Tests

### Green, Numerous, and Completely Brain-Dead

<p class="tagline" style="margin-top: 1.5em;">They pass. They cover. They verify nothing.</p>

<p class="small" style="margin-top: 2em;">A 30-min quickie on PIT mutation testing</p>

Note:
Open with energy. Read the tagline aloud.
Refrain "Green ≠ Alive" gets dropped after every act.

---

<span class="act-tag">Survivor #001</span>

## Hi, I'm *Alioune SY*

- Java architect &amp; dev advocate
- github.com/**syalioune**
- Repo: `github.com/syalioune/pit-the-walking-tests`

<div class="qr">
    <img src="repo-qr.svg" alt="QR code to github.com/syalioune/pit-the-walking-tests">
</div>

<p class="qr-caption">scan to clone</p>

---

<!-- .slide: data-background-color="#0a0a0a" -->

<span class="act-tag">Act I — Outbreak</span>

## "All tests passed."

## "Coverage: 100%." <!-- .element: class="fragment" -->

# Ship it 🚀 <!-- .element: class="fragment" -->

## …right? <!-- .element: class="fragment fade-in" style="color: #d33; margin-top: 1em;" -->

Note:
Beat each line. The "right?" is the trapdoor. Pause. Then —

---

## 30-second refresher

- **Line coverage** — did the test *execute* this line?
- **Branch coverage** — did the test enter *both arms* of the `if`?

<p class="fragment punchline">Both measure <span class="horde">execution</span>.</p>
<p class="fragment punchline">Neither measures <span class="alive">verification</span>.</p>

---

<!-- .slide: data-background-color="#1a0000" -->

# Coverage = <span class="horde">Execution</span>.

# Not <span class="alive">Verification</span>. <!-- .element: class="fragment" style="margin-top: 1em;" -->

<p class="fragment refrain" style="margin-top: 2em;">Green ≠ Alive.</p>

---

<!-- .slide: data-background-color="#0a0a0a" -->

<span class="act-tag">Act II — Patient Zero</span>

## 👨‍💻 Eight generations of walking tests

One `DiscountCalculator`.

Eight ways to fool the green bar.

<p class="small" style="margin-top: 1.5em;">→ switching to the IDE</p>

---

<span class="act-tag">After Act II</span>

## The horde meter

<table class="horde-meter">
<thead>
<tr><th>Generation</th><th>Line cov.</th><th>Branch cov.</th></tr>
</thead>
<tbody>
<tr><td>1. The Empty Husk</td>             <td class="cov">~25%</td><td class="cov">~0%</td></tr>
<tr><td>2. <code>assertNotNull</code></td> <td class="cov">~25%</td><td class="cov">~0%</td></tr>
<tr><td>3. The Mirror</td>                 <td class="cov">~25%</td><td class="cov">~0%</td></tr>
<tr><td>4. The Happy Path</td>             <td class="cov">~50%</td><td class="cov">~25%</td></tr>
<tr><td>5. <code>assertTrue(loose)</code></td><td class="cov">~50%</td><td class="cov">~25%</td></tr>
<tr><td>6. Try-Catch Swallow</td>          <td class="cov">~75%</td><td class="cov">~50%</td></tr>
<tr><td>7. AssertJ Theatre</td>            <td class="cov">~75%</td><td class="cov">~50%</td></tr>
<tr><td>8. Never the boundary</td>         <td class="cov">100%</td><td class="cov">100%</td></tr>
</tbody>
</table>

<p class="fragment punchline">
    <span class="alive">Eight green suites.</span>
    <span class="horde">Eight ways to verify nothing.</span>
</p>

<p class="fragment refrain">Green ≠ Alive.</p>

---

<span class="act-tag">Act III — Know Your Enemy</span>

## Mutation testing in 90 seconds

1. Take your code.
2. Make a tiny edit — a "mutant". <code class="small">a &lt; b → a &lt;= b</code> &nbsp; <code class="small">a + b → a − b</code> <!-- .element: class="fragment" -->
3. Re-run the tests. <!-- .element: class="fragment" -->
4. **Any** test fails → mutant <span class="alive">**killed ✓**</span> <!-- .element: class="fragment" -->
5. **All** still pass → mutant <span class="horde">**survived ☣**</span> <!-- .element: class="fragment" -->

<p class="fragment refrain">Infect the code. Listen for screams.</p>

---

## Survival kit

- **Mutant** — a synthetic bug PIT injects into the bytecode.
- <span class="alive">**Killed ✓**</span> — at least one test failed against the mutant.
- <span class="horde">**Survived ☣**</span> — every test still passed. Your suite missed it.
- **Equivalent** — semantically identical to the original. Can never be killed.
- **Timed out** — likely killed via infinite loop. Counts as killed.

---

## <span class="biohazard">☣</span> Equivalent mutants

The mutant *changes* the bytecode but the program *behaves* the same.

```java
// 1. Dead store — value overwritten anyway
int x = compute();    // mutated: int x = 0;

// 2. Branch a strict-then-non-strict comparison
//    where the boundary is unreachable in this context
if (size > 0)         // mutated: if (size >= 1)

// 3. Constant folding
int y = 5 * 2;        // mutated: int y = 10;

// 4. Unreachable mutation
if (TRUE) { … }       // mutated: if (FALSE) { … }
```

<ul style="margin-top: 0.6em;">
<li>Detecting equivalence is <strong>undecidable</strong> in general (halting problem cousin).</li>
<li>Pragmatic answer: cap your mutation score at <strong>80–90%</strong> and accept the noise.</li>
<li>PIT lets you <strong>suppress</strong> known equivalents via inline markers or <em>filters</em>:</li>
</ul>

```java
// $$$ pitest exclude $$$
```

<p class="fragment refrain">Friendly fire is real. Aim accordingly.</p>

---

## Mutation score

```text
score = killed / (total − equivalent)
```

The percentage of mutants your tests detect.

<p class="fragment"><span class="horde">100% line-covered</span> can score <span class="horde">30% mutation</span>.</p>
<p class="fragment"><span class="alive">70% line-covered</span> can score <span class="alive">90% mutation</span>.</p>
<p class="fragment punchline">Quality &gt; quantity.</p>

---

<span class="act-tag">The horde meter — revisited</span>

## Now with mutation score

<table class="horde-meter">
<thead>
<tr><th>Generation</th><th>Line cov.</th><th>Branch cov.</th><th>Mutation score</th></tr>
</thead>
<tbody>
<tr><td>1. The Empty Husk</td>             <td class="cov">~25%</td><td class="cov">~0%</td>  <td class="mut">~5%</td></tr>
<tr><td>2. <code>assertNotNull</code></td> <td class="cov">~25%</td><td class="cov">~0%</td>  <td class="mut">~10%</td></tr>
<tr><td>3. The Mirror</td>                 <td class="cov">~25%</td><td class="cov">~0%</td>  <td class="mut">~10%</td></tr>
<tr><td>4. The Happy Path</td>             <td class="cov">~50%</td><td class="cov">~25%</td> <td class="mut">~30%</td></tr>
<tr><td>5. <code>assertTrue(loose)</code></td><td class="cov">~50%</td><td class="cov">~25%</td><td class="mut">~30%</td></tr>
<tr><td>6. Try-Catch Swallow</td>          <td class="cov">~75%</td><td class="cov">~50%</td> <td class="mut">~35%</td></tr>
<tr><td>7. AssertJ Theatre</td>            <td class="cov">~75%</td><td class="cov">~50%</td> <td class="mut">~40%</td></tr>
<tr><td>8. Never the boundary</td>         <td class="cov">100%</td><td class="cov">100%</td>  <td class="mut">~45%</td></tr>
</tbody>
</table>

<p class="fragment punchline">
    <span class="alive">100% green.</span>
    <span class="horde">55% of mutants still walking.</span>
</p>

<p class="fragment refrain">Green ≠ Alive.</p>

---

## Why PIT?

- Operates on **bytecode**, not source. Fast.
- Mature — first release 2011. Used in Spring, Apache, your bank.
- Maven, Gradle, JUnit 4/5, TestNG.
- **Incremental analysis** — only re-mutates what changed.
- HTML report you can grep, link, screenshot.

<p class="fragment refrain">Headshots at the JVM.</p>

---

## How PIT actually works

<div class="cols">
<div>

### 1. Coverage pass
- Runs your suite **once**.
- Records, per test, which **lines** it touched.
- Builds a *line → tests* matrix.

### 2. Mutation pass
- Walks the bytecode of `targetClasses`.
- For each instruction, applies any matching **mutator**.
- Each mutation is a separate JVM run.

</div>
<div>

### 3. Test selection
- For mutant on line *L*, run **only** the tests that covered *L*.
- 90% of your tests are skipped per mutant. **This is why PIT is fast.**

### 4. Verdict per mutant
- Any test fails → <span class="alive">**killed ✓**</span>.
- All pass → <span class="horde">**survived ☣**</span>.
- Infinite loop → **timed-out** (kill).
- No covering test → **no coverage**.

</div>
</div>

<p class="refrain" style="margin-top: 0.4em;">Coverage matrix + bytecode rewriting + JVM = ~200 mutants/min.</p>

---

<!-- .slide: data-background-color="#0a0a0a" -->

<span class="act-tag">Act IV — Headshots with PIT</span>

## 🎯 `mvn -Ppit-walking verify`

Watch PIT massacre our walking tests.

<p class="small" style="margin-top: 1.5em;">→ switching to the terminal</p>

---

<span class="act-tag">After Act IV</span>

## The survivor map

- HTML at `target/pit-reports/index.html`
- Per-package, per-class breakdown
- Each surviving mutant highlighted on the source line
- Click → see which mutator was applied, what the test saw

<p class="fragment refrain">If it's pink, it's still walking.</p>

---

<span class="act-tag">Act V — The Bestiary</span>

## Mutators worth knowing

<table>
<thead>
<tr><th>Mutator</th><th>Before → After</th><th>Catches</th></tr>
</thead>
<tbody>
<tr><td><code>CONDITIONALS_BOUNDARY</code></td><td><code>a &lt; b</code> → <code>a &lt;= b</code></td><td>off-by-one</td></tr>
<tr><td><code>NEGATE_CONDITIONALS</code></td><td><code>a == b</code> → <code>a != b</code></td><td>flipped checks</td></tr>
<tr><td><code>MATH</code></td><td><code>a + b</code> → <code>a − b</code></td><td>swapped operators</td></tr>
<tr><td><code>VOID_METHOD_CALLS</code></td><td><code>logger.log(x)</code> → ⌀</td><td>missing <code>verify()</code></td></tr>
<tr><td><code>RETURN_VALS</code></td><td><code>return x</code> → <code>return null/0/&quot;&quot;</code></td><td>“returns the right thing”</td></tr>
<tr><td><code>EMPTY_RETURNS</code></td><td><code>return list</code> → <code>return []</code></td><td>“returns the right collection”</td></tr>
</tbody>
</table>

---

## Pick your hunting party

- **DEFAULTS** — fast, conservative. CI-friendly.
- **STRONGER** — adds `NULL_RETURNS`, `EMPTY_RETURNS`, `RETURN_VALS`, more boundary work. Catches subtler test gaps.
- **ALL** — every mutator. Slow. Mostly noise.

<p class="fragment refrain">Start with STRONGER. Promote nothing without justification.</p>

---

## Other Java mutation tools

| Tool | Approach | Pros | Cons |
|------|----------|------|------|
| **PIT** | Bytecode | Fast, mature, incremental, JUnit/TestNG | JVM-only |
| **Major** | Source (compiler plugin) | Research-grade, deterministic IDs | Setup-heavy, less Maven-native |
| **Descartes** | PIT plugin | "Extreme" mutators (always 0/null/empty) — ultra-fast | Coarser signal |
| **Jumble** | Bytecode (older) | Simple, lightweight | Stagnant, weaker tooling |
| **LittleDarwin** | Source AST | Multi-language ambitions | Slower, smaller community |

<p class="fragment refrain">In practice, in Java today: <span class="alive">PIT</span>. Everyone else is a footnote.</p>

---

## Mutation testing beyond Java

| Ecosystem | Tool | Notes |
|-----------|------|-------|
| **JS / TS / .NET / Scala** | **Stryker** family | The PIT of the polyglot world. Stryker.NET, Stryker4s. |
| **Python** | **mutmut**, **cosmic-ray** | mutmut for speed, cosmic-ray for distributed runs. |
| **Ruby** | **Mutant** | Long-running, integrates with RSpec/Minitest. |
| **Go** | **gremlins**, **go-mutesting** | gremlins is the modern pick. |
| **Rust** | **cargo-mutants** | Source-level, cargo-native. Active. |
| **C / C++ / LLVM** | **Mull** | Operates on LLVM IR. Closest analogue to PIT. |
| **Kotlin / Groovy / Scala (JVM)** | **PIT** | Just works on the bytecode. |

<p class="fragment refrain">Different runtimes, same idea: <span class="alive">prove the test mattered</span>.</p>

---

<!-- .slide: data-background-color="#0a0a0a" -->

<span class="act-tag">Act VI — Mockito ambush</span>

## 🥷 Why `verify()` is not optional

`VOID_METHOD_CALLS` is the silent killer.

<p class="small" style="margin-top: 1.5em;">→ switching to the IDE — <code>PriceServiceMockitoTest</code></p>

---

<!-- .slide: data-background-color="#0a0a0a" -->

<span class="act-tag">Act VII — The Horde is AI-Generated</span>

## The horde just got bigger

- LLMs generate tests at copy-paste speed.
- They *look* comprehensive — names, comments, docstrings.
- They hit 100% coverage almost for free.
- **They verify nothing.** <!-- .element: class="fragment horde" -->

<p class="fragment refrain" style="margin-top: 1.5em;">
"I shipped a 100%-covered PR an LLM wrote.<br>
It came back. It always comes back."
</p>

---

## AI test smells <span class="biohazard">🧟</span>

```java
// 1. assertNotNull theatre
assertNotNull(result);

// 2. The mirror
assertEquals(svc.compute(x), svc.compute(x));

// 3. The vague catch
assertThrows(Exception.class, () -> svc.compute(-1));

// 4. The empty Mockito
when(repo.find(any())).thenReturn(item);
svc.handle();   // (no verify)

// 5. The chained nothing
assertThat(result).isNotNull().isInstanceOf(Foo.class);
```

---

<!-- .slide: data-background-color="#001a00" -->

## Mutation score is

# your perimeter fence

- Fail PRs whose mutation score drops below threshold.
- AI-generated tests pass coverage gates. Mutation gates expose them.
- Cheap signal that your test diff *actually* verifies the code diff.

---

## Building the safe house

1. **Start scoped** — one critical package.
2. **Incremental analysis** in CI: `withHistory=true`. Only changed code is re-mutated.
3. **Two thresholds**: high for new code, lenient for legacy.
4. **Don't chase 100%** — equivalent mutants exist; aim for 80%+ where it matters.
5. **Treat survivors like TODOs** — review them, don't ignore them.

---

## Friendly fire

- **Cost** — every mutant runs the test suite. Use incremental + parallel.
- **Equivalent mutants** — semantically identical, can never be killed. Accept some noise.
- **Flaky tests** — amplified across *N* mutants. Fix flakiness first.
- **Boilerplate code** — getters, setters, builders inflate noise. Exclude them.

---

<!-- .slide: data-background-color="#0a0a0a" -->

## Aim for the branch.

- Coverage tells you the test *ran*.
- Mutation tells you the test *matters*.
- PIT is a `pom.xml` away. Run it on one package today.
- Use it as the AI guardrail — they keep coming.

<p style="margin-top: 1.5em;">
<code>github.com/syalioune/pit-the-walking-tests</code>
</p>

## Thanks 🧟‍♂️ <!-- .element: class="fragment" style="margin-top: 1.5em;" -->

<p class="fragment refrain">Green ≠ Alive.</p>
