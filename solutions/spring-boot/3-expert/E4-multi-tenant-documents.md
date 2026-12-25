# E4 - multi-tenant-documents

**Flaw**: two separate leaks.
1. `TenantFilter` never clears the context. A request without the header inherits the tenant previously served by that thread.
2. `InheritableThreadLocal` copies the value when a thread is **created**. Export pool threads therefore keep forever the tenant that caused their creation.

**Consequence**: one company's data goes to another. It is intermittent because everything depends on which thread is reused. Locally, the first exports are correct because their threads have just been created.

**Why the tests are green**: a single export, so a new thread, and always a header.

**Fix**
- Reject requests without a tenant, and clear the context in a `finally`.
- A plain `ThreadLocal`, with a `TaskDecorator` that copies then clears the context. Better still: pass the tenant as a parameter, `export(tenant)`.
- A second barrier in the database, such as row-level security.
- A test that exports for more tenants than there are threads.

**Secondary flaw**: `X-Tenant` is trusted blindly; the tenant must come from the authenticated identity.
