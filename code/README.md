# Walking tests — code companion

Live-demo project for the **The Walking Tests** quickie on PIT mutation testing.

## Stack

- Java 21
- JUnit 5.10
- Mockito 5.11
- AssertJ 3.25
- JaCoCo 0.8 (line/branch coverage)
- PIT 1.15 (`pitest-junit5-plugin` 1.2)

## Run the demo

```sh
mvn test                                # green bar
mvn verify                              # green bar + JaCoCo HTML report
mvn -Ppit verify                        # full mutation testing
xdg-open target/pit-reports/index.html  # the survivor map
xdg-open target/site/jacoco/index.html  # the line-coverage map
```

Or run the wrapper. The first argument selects the Maven profile
(defaults to `pit`):

```sh
./scripts/demo.sh                 # full run, -Ppit
./scripts/demo.sh pit-walking     # Act 4 "before"
./scripts/demo.sh pit-robust      # Act 4 "after"
./scripts/demo.sh pit-mockito     # Act 5
./scripts/demo.sh pit-aislop      # Act 6
```

## Maven profiles

The `pit` profile runs the full mutation suite. Each `pit-<act>` profile
narrows `<targetTests>` to a single test class so the demo stays fast and
the speaker can rerun PIT between every slide without waiting for the
whole project.

| Profile | Target tests | Used in |
|---------|--------------|---------|
| `pit`         | every test class             | the "real" CI score |
| `pit-walking` | `DiscountCalculatorWalkingTest` | Act 4 "before" — survivors everywhere |
| `pit-robust`  | `DiscountCalculatorRobustTest`  | Act 4 "after" — kills almost everything |
| `pit-mockito` | `PriceServiceMockitoTest`       | Act 5 — `VOID_METHOD_CALLS` ambush |
| `pit-aislop`  | `DiscountCalculatorAiSlopTest`  | Act 6 — AI test smell |

```sh
mvn -Ppit-walking verify
mvn -Ppit-robust  verify
mvn -Ppit-mockito verify
mvn -Ppit-aislop  verify
```

You can also override the scope at the command line:

```sh
mvn -Ppit verify -Dpit.targetTests='com.syalioune.pit.DiscountCalculatorWalkingTest$Gen8*'
```

## What's in here

### Production code (`src/main/java/com/syalioune/pit/`)

- `DiscountCalculator` — bracketed discount tiers + loyalty bonus + promo code.
  Designed so several PIT mutators happily survive a trivial test suite.
- `PriceService` + `PriceRepository` + `AuditLogger` — for the Mockito ambush.

### Tests (`src/test/java/com/syalioune/pit/`)

- **`DiscountCalculatorWalkingTest`** — Act 2 centerpiece. Eight `@Nested`
  generations of brain-dead-but-green tests. Coverage climbs to 100%, mutation
  score plateaus around 45%.
- **`DiscountCalculatorRobustTest`** — Act 4. Parameterized boundary tests that
  actually kill the mutants the walking tests let through.
- **`DiscountCalculatorAiSlopTest`** — Act 6. A pastiche of LLM-generated
  tests: verbose, ostensibly comprehensive, asserts almost nothing of value.
- **`PriceServiceMockitoTest`** — Act 5. Two methods, one disabled. The
  `_BEFORE_` version lets `VOID_METHOD_CALLS` survive; remove `@Disabled`
  from `_AFTER_` to watch it die.

## Live-demo cheat-sheet

**Act 2 — eight generations**

Open `DiscountCalculatorWalkingTest`, scroll through `Gen1_*` → `Gen8_*`.
The audience watches the green checkmarks pile up; reveal that `Gen8` already
hits 100% coverage. Confirm it with JaCoCo:

```sh
mvn verify
xdg-open target/site/jacoco/index.html
```

**Act 4 — first PIT run**

```sh
mvn -Ppit-walking verify
```

Open `target/pit-reports/index.html`. Click `DiscountCalculator`. Survivors
highlighted in pink. Now switch to the robust suite:

```sh
mvn -Ppit-robust verify
```

…and re-open the report. Almost every mutant dies.

**Act 5 — Mockito ambush**

```sh
mvn -Ppit-mockito verify
```

Point out `VOID_METHOD_CALLS` survives on `auditLogger.log(...)`.
Remove `@Disabled` from `priceFor_AFTER_returnsPriceAndAudits`. Re-run.
Mutant killed.

**Act 6 — AI slop**

```sh
mvn -Ppit-aislop verify
```

Mutation score: brutal.
