# B11 - support-tickets

**Flaw**: the `SupportTicket` entity is used as the request body and as the response. The published contract is therefore the database table.

**Consequence**
- Swagger asks the customer for `id`, `version`, `createdAt`, `internalStatus`, `internalNote` and `assignedAgent`.
- These fields are really accepted: a customer can open a ticket that is already closed.
- `save()` updates when the `id` exists. Sending the `id` and `version` of an existing ticket **overwrites it**: this was reproduced.
- The response reveals internal notes.
- Renaming a column changes the public API.

**Why the tests are green**: they send only the three legitimate fields, and `internalStatus` in the response is even checked.

**Fix**: one DTO for input, one for output.

```java
public record OpenTicketRequest(@NotBlank @Email String customerEmail,
                                @NotBlank String subject,
                                @NotBlank String message) {
}

public record TicketResponse(Long id, String subject, LocalDateTime createdAt) {
}
```

This needs `spring-boot-starter-validation`, and `@Valid` on the request body.

**Trap**: hiding fields with `@Schema(hidden = true)`. Swagger looks clean, but the API still accepts them. `@JsonProperty(access = READ_ONLY)` does block input, but you must remember it for every new field.

**Difference from B3**: B3 is about leaked passwords and roles; here, the subject is the published contract and overwriting existing data.
