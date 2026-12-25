# 35 Spring Boot cases to improve

- `1-beginner`: B1 to B12
- `2-intermediate`: I1 to I15
- `3-expert`: E1 to E8

Each case is an independent Maven project, with a `README.md` that gives the context and the symptom.
E6 contains three small applications that call each other.
All the tests are green: that is part of the problem.

Requirements: JDK 17 or later, and Maven. Run these commands from the `spring-boot` folder:

    mvn test                                   # all cases
    mvn -pl 1-beginner/B1-online-shop test     # a single case

B10 and B11 have a Swagger page: run `mvn spring-boot:run` in their folder, then open
<http://localhost:8080/swagger-ui.html>.

The answers are in [solutions/spring-boot](../solutions/spring-boot/README.md), one file per case. Try to explain the problem
yourself before opening them.
