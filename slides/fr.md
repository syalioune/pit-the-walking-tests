---
title: "The Walking Tests — Tests de mutation avec PIT"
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

<p class="quarantine">⚠ Zone de Quarantaine ⚠</p>

# The <span class="blood">Walking</span> Tests

### Verts, nombreux, et complètement décérébrés

<p class="tagline" style="margin-top: 1.5em;">Ils passent. Ils couvrent. Ils ne vérifient rien.</p>

<p class="small" style="margin-top: 2em;">Quickie de 30 min sur le mutation testing avec PIT</p>

Note:
Ouvrir avec énergie. Lire la tagline à voix haute.
Le refrain « Green ≠ Alive » tombe après chaque acte.

---

<span class="act-tag">Survivant n°001</span>

## Bonjour, je suis *Alioune SY*

- Architecte Java &amp; dev advocate
- github.com/**syalioune**
- Repo : `github.com/syalioune/pit-the-walking-tests`

<div class="qr">
    <img src="repo-qr.svg" alt="QR code vers github.com/syalioune/pit-the-walking-tests">
</div>

<p class="qr-caption">scannez pour cloner</p>

---

<!-- .slide: data-background-color="#0a0a0a" -->

<span class="act-tag">Acte I — Épidémie</span>

## « Tous les tests passent. »

## « Couverture : 100%. » <!-- .element: class="fragment" -->

# On déploie 🚀 <!-- .element: class="fragment" -->

## …pas vrai ? <!-- .element: class="fragment fade-in" style="color: #d33; margin-top: 1em;" -->

Note:
Marquer chaque ligne. Le « pas vrai ? » est la trappe. Pause. Ensuite —

---

## Rappel de 30 secondes

- **Line coverage** — le test a-t-il *exécuté* cette ligne ?
- **Branch coverage** — le test est-il entré dans *les deux branches* du `if` ?

<p class="fragment punchline">Les deux mesurent l'<span class="horde">exécution</span>.</p>
<p class="fragment punchline">Aucune ne mesure la <span class="alive">vérification</span>.</p>

---

<!-- .slide: data-background-color="#1a0000" -->

# Coverage = <span class="horde">Exécution</span>.

# Pas <span class="alive">Vérification</span>. <!-- .element: class="fragment" style="margin-top: 1em;" -->

<p class="fragment refrain" style="margin-top: 2em;">Green ≠ Alive.</p>

---

<!-- .slide: data-background-color="#0a0a0a" -->

<span class="act-tag">Acte II — Patient Zéro</span>

## 👨‍💻 Huit générations de Walking Tests

Un seul `DiscountCalculator`.

Huit façons de tromper la barre verte.

<p class="small" style="margin-top: 1.5em;">→ on passe à l'IDE</p>

---

<span class="act-tag">Après l'Acte II</span>

## The horde meter

<table class="horde-meter">
<thead>
<tr><th>Génération</th><th>Line cov.</th><th>Branch cov.</th></tr>
</thead>
<tbody>
<tr><td>1. The Empty Husk</td>               <td class="cov">~25%</td><td class="cov">~0%</td></tr>
<tr><td>2. <code>assertNotNull</code></td>   <td class="cov">~25%</td><td class="cov">~0%</td></tr>
<tr><td>3. The Mirror</td>                   <td class="cov">~25%</td><td class="cov">~0%</td></tr>
<tr><td>4. The Happy Path</td>               <td class="cov">~50%</td><td class="cov">~25%</td></tr>
<tr><td>5. <code>assertTrue</code> permissif</td><td class="cov">~50%</td><td class="cov">~25%</td></tr>
<tr><td>6. Try-Catch Swallow</td>            <td class="cov">~75%</td><td class="cov">~50%</td></tr>
<tr><td>7. AssertJ Theatre</td>              <td class="cov">~75%</td><td class="cov">~50%</td></tr>
<tr><td>8. Never the boundary</td>           <td class="cov">100%</td><td class="cov">100%</td></tr>
</tbody>
</table>

<p class="fragment punchline">
    <span class="alive">Huit suites vertes.</span>
    <span class="horde">Huit façons de ne rien vérifier.</span>
</p>

<p class="fragment refrain">Green ≠ Alive.</p>

---

<span class="act-tag">Acte III — Know Your Enemy</span>

## Mutation testing en 90 secondes

1. Prends ton code.
2. Modifie un détail — un « mutant ». <code class="small">a &lt; b → a &lt;= b</code> &nbsp; <code class="small">a + b → a − b</code> <!-- .element: class="fragment" -->
3. Relance les tests. <!-- .element: class="fragment" -->
4. **Au moins un** test échoue → mutant <span class="alive">**tué ✓**</span> <!-- .element: class="fragment" -->
5. **Tous** passent → mutant <span class="horde">**survivant ☣**</span> <!-- .element: class="fragment" -->

<p class="fragment refrain">Infecte le code. Écoute les cris.</p>

---

## Kit de survie

- **Mutant** — un bug synthétique injecté dans le bytecode.
- <span class="alive">**Killed ✓**</span> — au moins un test a échoué face au mutant.
- <span class="horde">**Survived ☣**</span> — tous les tests passent. Ta suite l'a raté.
- **Equivalent** — sémantiquement identique à l'original, jamais killable.
- **Timed out** — probablement killé via boucle infinie. Compté comme killed.

---

## <span class="biohazard">☣</span> Les mutants équivalents

Le mutant *change* le bytecode mais le programme se *comporte* pareil.

```java
// 1. Dead store — la valeur est écrasée ensuite
int x = compute();    // muté : int x = 0;

// 2. Strict vs. non-strict
//    quand la borne est inatteignable ici
if (size > 0)         // muté : if (size >= 1)

// 3. Constant folding
int y = 5 * 2;        // muté : int y = 10;

// 4. Mutation inatteignable
if (TRUE) { … }       // muté : if (FALSE) { … }
```

<ul style="margin-top: 0.6em;">
<li>Détecter l'équivalence est <strong>indécidable</strong> en général (cousin du halting problem).</li>
<li>Réponse pragmatique : viser <strong>80–90%</strong> max et accepter le bruit.</li>
<li>PIT permet de <strong>filtrer</strong> les équivalents connus via des marqueurs inline ou des <em>filters</em> :</li>
</ul>

```java
// $$$ pitest exclude $$$
```

<p class="fragment refrain">Le friendly fire existe. Vise en conséquence.</p>

---

## Mutation score

```text
score = killed / (total − equivalent)
```

Le pourcentage de mutants détectés par tes tests.

<p class="fragment"><span class="horde">100% line coverage</span> peut donner <span class="horde">30% de mutation</span>.</p>
<p class="fragment"><span class="alive">70% line coverage</span> peut donner <span class="alive">90% de mutation</span>.</p>
<p class="fragment punchline">Qualité &gt; quantité.</p>

---

<span class="act-tag">The horde meter — revisité</span>

## Avec le mutation score

<table class="horde-meter">
<thead>
<tr><th>Génération</th><th>Line cov.</th><th>Branch cov.</th><th>Mutation score</th></tr>
</thead>
<tbody>
<tr><td>1. The Empty Husk</td>               <td class="cov">~25%</td><td class="cov">~0%</td>  <td class="mut">~5%</td></tr>
<tr><td>2. <code>assertNotNull</code></td>   <td class="cov">~25%</td><td class="cov">~0%</td>  <td class="mut">~10%</td></tr>
<tr><td>3. The Mirror</td>                   <td class="cov">~25%</td><td class="cov">~0%</td>  <td class="mut">~10%</td></tr>
<tr><td>4. The Happy Path</td>               <td class="cov">~50%</td><td class="cov">~25%</td> <td class="mut">~30%</td></tr>
<tr><td>5. <code>assertTrue</code> permissif</td><td class="cov">~50%</td><td class="cov">~25%</td><td class="mut">~30%</td></tr>
<tr><td>6. Try-Catch Swallow</td>            <td class="cov">~75%</td><td class="cov">~50%</td> <td class="mut">~35%</td></tr>
<tr><td>7. AssertJ Theatre</td>              <td class="cov">~75%</td><td class="cov">~50%</td> <td class="mut">~40%</td></tr>
<tr><td>8. Never the boundary</td>           <td class="cov">100%</td><td class="cov">100%</td>  <td class="mut">~45%</td></tr>
</tbody>
</table>

<p class="fragment punchline">
    <span class="alive">100% vert.</span>
    <span class="horde">55% des mutants encore debout.</span>
</p>

<p class="fragment refrain">Green ≠ Alive.</p>

---

## Pourquoi PIT ?

- Travaille au niveau **bytecode**, pas source. Rapide.
- Mature — première release en 2011. Utilisé par Spring, Apache, ta banque.
- Maven, Gradle, JUnit 4/5, TestNG.
- **Incremental analysis** — ne re-mute que ce qui a changé.
- Rapport HTML que tu peux grep, linker, screenshot.

<p class="fragment refrain">Headshots à la JVM.</p>

---

## Comment PIT fonctionne (en vrai)

<div class="cols">
<div>

### 1. Coverage pass
- Lance la suite **une fois**.
- Note, par test, les **lignes** touchées.
- Construit une matrice *ligne → tests*.

### 2. Mutation pass
- Parcourt le bytecode des `targetClasses`.
- Pour chaque instruction, applique les **mutators** compatibles.
- Chaque mutation = un run JVM dédié.

</div>
<div>

### 3. Test selection
- Pour un mutant en ligne *L*, ne lance **que** les tests qui couvrent *L*.
- 90% des tests sont skippés par mutant. **C'est pour ça que PIT est rapide.**

### 4. Verdict par mutant
- Un test qui échoue → <span class="alive">**killed ✓**</span>.
- Tout passe → <span class="horde">**survived ☣**</span>.
- Boucle infinie → **timed-out** (killed).
- Aucun test couvrant → **no coverage**.

</div>
</div>

<p class="refrain" style="margin-top: 0.4em;">Coverage matrix + bytecode rewriting + JVM = ~200 mutants/min.</p>

---

<!-- .slide: data-background-color="#0a0a0a" -->

<span class="act-tag">Acte IV — Headshots avec PIT</span>

## 🎯 `mvn -Ppit-walking verify`

Regarde PIT massacrer nos Walking Tests.

<p class="small" style="margin-top: 1.5em;">→ on passe au terminal</p>

---

<span class="act-tag">Après l'Acte IV</span>

## The survivor map

- HTML dans `target/pit-reports/index.html`
- Découpage par package, par classe
- Chaque mutant survivant surligné sur sa ligne source
- Clic → quel mutator a été appliqué, ce que les tests ont vu

<p class="fragment refrain">Si c'est rose, ça marche encore.</p>

---

<span class="act-tag">Acte V — The Bestiary</span>

## Les mutators à connaître

<table>
<thead>
<tr><th>Mutator</th><th>Avant → Après</th><th>Détecte</th></tr>
</thead>
<tbody>
<tr><td><code>CONDITIONALS_BOUNDARY</code></td><td><code>a &lt; b</code> → <code>a &lt;= b</code></td><td>off-by-one</td></tr>
<tr><td><code>NEGATE_CONDITIONALS</code></td><td><code>a == b</code> → <code>a != b</code></td><td>conditions inversées</td></tr>
<tr><td><code>MATH</code></td><td><code>a + b</code> → <code>a − b</code></td><td>opérateurs échangés</td></tr>
<tr><td><code>VOID_METHOD_CALLS</code></td><td><code>logger.log(x)</code> → ⌀</td><td><code>verify()</code> manquant</td></tr>
<tr><td><code>RETURN_VALS</code></td><td><code>return x</code> → <code>return null/0/&quot;&quot;</code></td><td>« retourne la bonne chose »</td></tr>
<tr><td><code>EMPTY_RETURNS</code></td><td><code>return list</code> → <code>return []</code></td><td>« retourne la bonne collection »</td></tr>
</tbody>
</table>

---

## Choisis ton équipe de chasse

- **DEFAULTS** — rapide, conservateur. CI-friendly.
- **STRONGER** — ajoute `NULL_RETURNS`, `EMPTY_RETURNS`, `RETURN_VALS`, plus de boundaries. Attrape les trous subtils.
- **ALL** — tous les mutators. Lent. Surtout du bruit.

<p class="fragment refrain">Commence par STRONGER. Ne promeut rien sans justification.</p>

---

## Autres outils de mutation testing en Java

| Outil | Approche | Pour | Contre |
|-------|----------|------|--------|
| **PIT** | Bytecode | Rapide, mature, incremental, JUnit/TestNG | JVM uniquement |
| **Major** | Source (plugin compilateur) | Recherche, IDs déterministes | Setup lourd, peu Maven-natif |
| **Descartes** | Plugin PIT | Mutators « extrêmes » (toujours 0/null/empty) — ultra-rapide | Signal grossier |
| **Jumble** | Bytecode (ancien) | Simple, léger | Stagnant, tooling faible |
| **LittleDarwin** | AST source | Ambitions multi-langages | Plus lent, communauté plus petite |

<p class="fragment refrain">En pratique, en Java aujourd'hui : <span class="alive">PIT</span>. Le reste, c'est une note de bas de page.</p>

---

## Mutation testing hors Java

| Écosystème | Outil | Notes |
|------------|-------|-------|
| **JS / TS / .NET / Scala** | Famille **Stryker** | Le PIT du monde polyglotte. Stryker.NET, Stryker4s. |
| **Python** | **mutmut**, **cosmic-ray** | mutmut pour la vitesse, cosmic-ray pour les runs distribués. |
| **Ruby** | **Mutant** | Référence historique, intégré à RSpec/Minitest. |
| **Go** | **gremlins**, **go-mutesting** | gremlins est le choix moderne. |
| **Rust** | **cargo-mutants** | Source-level, natif cargo. Actif. |
| **C / C++ / LLVM** | **Mull** | Travaille sur l'IR LLVM. L'analogue le plus proche de PIT. |
| **Kotlin / Groovy / Scala (JVM)** | **PIT** | Marche directement sur le bytecode. |

<p class="fragment refrain">Runtimes différents, même idée : <span class="alive">prouver que le test sert à quelque chose</span>.</p>

---

<!-- .slide: data-background-color="#0a0a0a" -->

<span class="act-tag">Acte VI — Mockito ambush</span>

## 🥷 Pourquoi `verify()` n'est pas optionnel

`VOID_METHOD_CALLS` est le tueur silencieux.

<p class="small" style="margin-top: 1.5em;">→ on passe à l'IDE — <code>PriceServiceMockitoTest</code></p>

---

<!-- .slide: data-background-color="#0a0a0a" -->

<span class="act-tag">Acte VII — The Horde is AI-Generated</span>

## La horde vient de grossir

- Les LLMs génèrent des tests à la vitesse du copier-coller.
- Ils *ont l'air* complets — noms, commentaires, docstrings.
- Ils atteignent 100% de coverage quasi gratuitement.
- **Ils ne vérifient rien.** <!-- .element: class="fragment horde" -->

<p class="fragment refrain" style="margin-top: 1.5em;">
« J'ai mergé une PR 100% couverte écrite par un LLM.<br>
Elle est revenue. Elles reviennent toujours. »
</p>

---

## AI test smells <span class="biohazard">🧟</span>

```java
// 1. assertNotNull pour la forme
assertNotNull(result);

// 2. Le mirror
assertEquals(svc.compute(x), svc.compute(x));

// 3. Le catch flou
assertThrows(Exception.class, () -> svc.compute(-1));

// 4. Le Mockito vide
when(repo.find(any())).thenReturn(item);
svc.handle();   // (pas de verify)

// 5. La chaîne creuse
assertThat(result).isNotNull().isInstanceOf(Foo.class);
```

---

<!-- .slide: data-background-color="#001a00" -->

## Le mutation score est

# ta clôture périmétrique

- Bloque les PR qui font tomber le score sous le seuil.
- Les tests générés par IA passent les coverage gates. Pas les mutation gates.
- Signal pas cher : ton diff de tests vérifie *vraiment* le diff de code.

---

## Construire l'abri

1. **Commence ciblé** — un seul package critique.
2. **Incremental analysis** en CI : `withHistory=true`. Seul le code modifié est re-muté.
3. **Deux seuils** : élevé pour le nouveau code, indulgent pour le legacy.
4. **Ne vise pas 100%** — les équivalents existent ; vise 80%+ là où ça compte.
5. **Traite les survivants comme des TODO** — relis-les, ne les ignore pas.

---

## Friendly fire

- **Coût** — chaque mutant relance la suite. Incremental + parallèle.
- **Mutants équivalents** — sémantiquement identiques, jamais killable. Accepter le bruit.
- **Tests flaky** — amplifiés sur *N* mutants. Corrige le flaky d'abord.
- **Code boilerplate** — getters, setters, builders gonflent le bruit. Exclure.

---

<!-- .slide: data-background-color="#0a0a0a" -->

## Aim for the branch.

- Le coverage te dit que le test *a tourné*.
- La mutation te dit que le test *compte*.
- PIT, c'est un `pom.xml`. Lance-le sur un package aujourd'hui.
- Sers-t'en comme garde-fou IA — ils continuent de venir.

<p style="margin-top: 1.5em;">
<code>github.com/syalioune/pit-the-walking-tests</code>
</p>

## Merci 🧟‍♂️ <!-- .element: class="fragment" style="margin-top: 1.5em;" -->

<p class="fragment refrain">Green ≠ Alive.</p>
