# E5 - customer-records

**Flaw**: the migrations assume an empty database and an instant update of every server.

**Consequence, in order**
1. V2 adds `email NOT NULL` with no default value: it fails as soon as there is one customer in the database.
2. Even once fixed, V2 renames `full_name` while two instances still use the old name: they start failing.
3. The unique index fails if emails are filled with the same value, and creating it may block writes on a large table.
4. V3 drops `phone`: rolling back to version 1 becomes impossible, and the data is lost.

**Why the tests are green**: CI starts from an empty database, with a single version of the code.

**Fix**: *expand / contract*, over several releases.

| Release | Database | Code |
|---|---|---|
| 1 | Add `name` and `email`, both optional | Writes to `name` and `full_name`, reads the old one |
| 2 | Backfill existing rows in batches | Reads `name`, still writes to both |
| 3 | Make `name` mandatory, `full_name` optional | Uses only `name` |
| 4 | Drop `full_name` and `phone`, after a backup | Unchanged |

The email needs a business decision: what happens to customers who don't have one? Test migrations on a populated database, with the same engine as production.
