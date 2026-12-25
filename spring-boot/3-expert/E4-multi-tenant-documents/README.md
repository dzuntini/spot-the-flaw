# E4 - Multi-tenant documents

A single application serves several companies. The `X-Tenant` header identifies the current company,
and each one must only see its own documents. Exports run in the background.

**What the team says**: "ACME received GLOBEX's export. We can't reproduce it locally."

Your turn: there are two separate leaks. Find them and explain why they are intermittent.
