# I12 - store-locator

**Flaw**: version 1.5.0 renames, moves and retypes fields of a public API, without a new version or a transition period.

**Consequence**: `name`, `phone` and `openNow` have disappeared. The mobile app reads missing values, hence "closed" and no phone number. An installed app cannot be updated on demand.

**Why the tests are green**: they were changed together with the code. They follow the code; they do not protect the contract.

**Fix**
1. Right now: put the old fields back alongside the new ones.
2. Next: publish the new format under a new version (`/api/v2/stores`), announce an end date for the old one and measure who still uses it.
3. In CI: compare the response with `docs/mobile-app-3.2-expected.json`, or use contract tests (Pact, Spring Cloud Contract).

**Rule to remember**: adding an optional field is usually safe; removing, renaming or changing a type is not.

**To discuss**: is a new version worth it just to make JSON "nicer"?
