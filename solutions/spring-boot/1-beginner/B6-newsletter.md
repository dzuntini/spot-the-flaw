# B6 - newsletter

**Flaw**: secrets live in the repository: the live key and backup password in `application-prod.properties`, `ADMIN_TOKEN` in `NewsletterController`. `MailProvider` also logs the key at startup.

**Consequence**: anyone with a copy of the code, a backup or the logs can send emails in our name. Keeping the repository private does not help once a laptop is stolen.

**Why the tests are green**: they use the hard-coded token themselves, as if it were normal.

**Fix, in this order**
1. **Revoke** the exposed keys and create new ones. This comes before any code change.
2. Check the provider's logs to see what the key was used for.
3. Read secrets from environment variables or a vault (`mail.provider.api-key=${MAIL_API_KEY}`), with no default value, so that startup fails if one is missing.
4. Remove the key from the logs, and add a secret scanner to CI.

**Trap**: deleting the line in a new commit. The key stays in the Git history.

**Secondary flaws**: a shared token instead of real authentication, email addresses in the logs, no unsubscribe option.
