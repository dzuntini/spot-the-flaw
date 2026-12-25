# I15 - parts-catalog

**Flaw**: code that is no longer used stays in the application because nobody dares to remove it. Some of it is still executed and costs resources.

| Element | Verdict | Why |
|---|---|---|
| `LegacyPartCache` | Unused, and expensive | Loads 200,000 entries at startup and every 5 minutes; nobody reads them |
| JPA and H2 dependencies | Unused, and expensive | A database and Hibernate start with no entity at all |
| `LegacyPriceCalculator` | Unused | Only its own test calls it |
| Commented-out code in `PartService` | Unused | Git already keeps the history |
| `OldPartSearch` and its flag | Probably unused | Disabled here, but check the production configuration: an environment variable can turn it on |
| `FixedWidthPartExporter` | **Can't tell** | No direct call, but reachable through `/parts/export?format=fixed` |

**Consequence**: slower startup, wasted memory, more dependencies to patch, and newcomers who study code that does nothing. Measured: removing the first five elements takes the application from 246 to 162 Spring beans, and the search and export tests still pass.

**Why the tests are green**: `LegacyPriceCalculatorTest` and `OldPartSearchTest` keep dead code alive. They improve coverage while protecting nothing useful.

**Fix, step by step**
1. **Look for usages** in the code, but also by bean name, configuration, reflection, scheduled jobs and URLs.
2. **Measure in production** when the code is not enough: a log or a counter on each use of `format=fixed`. Wait for a full business cycle, including the end of month and the end of year.
3. **Announce** the removal to the possible users of the API.
4. **Delete** in small separate commits, one subject at a time, so that each is easy to revert. Also delete the tests, properties, dependencies and `@EnableScheduling` that are left over.

**Traps**
- Deleting `FixedWidthPartExporter` because the IDE says "no usages": Spring injects it through `Map<String, PartExporter>`. Every test would stay green, since none covers that format.
- Commenting code out instead of deleting it.
- Doing one huge clean-up commit that also contains features.
- `@Deprecated` without a removal date: here, it has lasted since 2019.

**To discuss**: who has the right to decide that a feature is dead? How do you avoid getting here again: an expiry date on every feature flag, and removal of the old code included in the definition of done?
