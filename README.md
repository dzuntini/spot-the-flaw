# Spot the flaw

Small applications that work, with green tests, but that hide a design, testing, security or planning flaw.

The goal is not only to fix them. It is to **talk about them**: explain what is wrong, why it matters, which solutions
are possible and why you would choose one over another. This makes them a good basis for a technical interview, a pair
review or a team workshop.

## Exercises

| Technology | Cases | Start here |
|---|---|---|
| Spring Boot | 35 | [Exercises](spring-boot/README.md) · [Solutions](solutions/spring-boot/README.md) (spoilers) |

More technologies will follow, starting with Angular.

Each technology has three levels, and case numbers start with the level:

- `1-beginner`: B1, B2...
- `2-intermediate`: I1, I2...
- `3-expert`: E1, E2...

## How to work on a case

1. Read the case's `README.md`: it gives the context and the symptom, not the answer.
2. Read the code **and the tests**. Why are they green?
3. Explain the problem out loud: what happens, when, and who is affected.
4. Suggest at least two solutions and compare them.
5. Only then, fix the code, starting with a test that reveals the flaw.
6. Compare with the solution. It is one possible answer, not the only one.

## In an interview

Pick one or two cases suited to the level, and allow 20 to 30 minutes for each. The code does not have to be fixed: the
conversation is what counts.

**Questions to keep the discussion going**

- What would you look at first, and why?
- What happens in production? Under load? With two servers?
- Which test would have caught this?
- What would you do today, and what would you plan for later?
- What do you need to ask the business before changing anything?
- When would your solution be a bad idea?

**What to listen for**

- A clear line of reasoning, including the leads that were dropped.
- The impact on users, not just "it's bad practice".
- Trade-offs that are stated openly.
- The ability to say "I don't know, here is how I would check".

The solutions are public, so someone may already have read them. That is not a problem: ask them to defend their choice,
or change the context ("and if there were ten times more traffic?").

## Repository layout

    spring-boot/              exercises
    solutions/spring-boot/    answers, one file per case

All secrets and personal data in the exercises are fake. The code is deliberately flawed: do not reuse it in production.
