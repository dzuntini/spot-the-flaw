# B5 - meeting-rooms

**Flaw**: `ReservationController` catches everything and returns a 200 with a message, or an empty body when the reservation does not exist.

**Consequence**: the mobile app sees a success and monitoring sees no errors. So the problem is in the API.

**Why the tests are green**: `roomIsRequired` checks the message but not the HTTP status.

**Fix**: let business exceptions propagate and translate them in one place.

```java
@RestControllerAdvice
class ErrorHandler {
    @ExceptionHandler(RoomTakenException.class)
    ProblemDetail taken(RoomTakenException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }
}
```

Expected statuses: 201 on creation, 400 for an invalid request, 404 when not found, 409 when the room is taken.

**Secondary flaws**: `Object` as return type, `printStackTrace`, technical message exposed when `room` is missing.
