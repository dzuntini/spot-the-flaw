# I1 - blog

**Flaw**: `ArticleService.listPublished()` loads every article, filters and sorts in Java, then triggers queries for each author and each comment list.

**Consequence**: measured, 41 SQL queries for 20 articles by 20 authors. Loading all comments just to count them also costs memory.

**Why the tests are green**: two articles in the database, and no check on the number of queries.

**Fix**: a paginated projection, filtered, sorted and counted by the database.

```java
@Query("""
    select new com.example.blog.ArticleSummary(a.id, a.title, au.name, size(a.comments))
    from Article a join a.author au
    where a.published = true order by a.publicationDate desc""")
Page<ArticleSummary> listPublished(Pageable page);
```

For 20 articles, a page of 10 now takes 2 queries: the page and the total. Add a test that caps the number of queries using Hibernate statistics.

**Trap**: making the relations `EAGER` solves nothing.
