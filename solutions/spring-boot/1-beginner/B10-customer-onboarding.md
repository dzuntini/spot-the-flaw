# B10 - customer-onboarding

**Flaw**: the API takes and returns `Map<String, Map<String, Object>>`. The fifteen fields exist only as text keys and casts in `OnboardingService`.

**Consequence**
- Swagger shows only `additionalProp1`, so nobody can call the API without reading the code.
- A missing block causes a `NullPointerException`, hence a 500 instead of a 400.
- A typo is invisible: the service reads `"langage"` instead of `"language"`, so the language is always lost.
- The compiler and the IDE cannot help: no renaming, no search for usages.

**Why the tests are green**: they send the language but never check it in the response.

**Fix**: dedicated, validated DTOs for the request and the response.

```java
public record CreateCustomerRequest(
        @NotNull @Valid Identity identity,
        @NotNull @Valid Address address,
        @NotNull @Valid Contact contact,
        @NotNull @Valid Company company,
        @NotNull @Valid Options options) {
}

public record Identity(@NotBlank String firstName, @NotBlank String lastName,
                       @NotNull @Past LocalDate birthDate, String nationality) {
}
```

With `@Valid @RequestBody CreateCustomerRequest`, Swagger documents each field and Spring returns a 400 for an invalid request. This needs `spring-boot-starter-validation`.

**To discuss**: a `Map` remains reasonable for data that is truly free-form, such as labels chosen by the user.
