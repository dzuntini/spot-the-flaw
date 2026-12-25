# B3 - user-directory

**Flaw**: `User` is the table, the request and the response all at once.

**Consequence**
- `GET /users` returns passwords.
- `POST` with `"role": "ADMIN"` creates an administrator.
- `PUT` without a password erases the existing one.

**Why the tests are green**: they check what is present, never what should be absent.

**Fix**: separate DTOs (`SignUpRequest`, `UpdateProfileRequest`, `UserResponse`), and a `PUT` that loads the entity and changes only the allowed fields.

**Secondary flaws**: password stored in plain text (use BCrypt), no authentication, no validation, email not unique.
