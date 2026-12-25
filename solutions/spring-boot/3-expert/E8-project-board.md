# E8 - project-board

**Flaw**: `Project` contains all tasks, members and comments. Every change loads the whole and increases the same `@Version`.

**Consequence**
- Adding one comment to a project with 50 tasks and 50 comments loads 102 entities: this was measured.
- Two people commenting at the same time conflict, although they are not touching the same thing.

**Why the tests are green**: tiny projects, and one user at a time.

**Fix**: reduce the aggregate to what must be consistent immediately.
- `Task` and `Comment` become aggregates of their own, linked by `projectId`.
- Checking that the author is a member becomes a query: `existsByProjectIdAndName`.
- `progress` and `activity` are computed on read, or updated shortly afterwards by an event.

```java
@Transactional
public void addComment(Long projectId, String author, String text) {
    if (!members.existsByProjectIdAndName(projectId, author)) {
        throw new NotAMemberException(author);
    }
    comments.save(new Comment(projectId, author, text));
}
```

**Traps**: removing `@Version`, which replaces visible conflicts with silent data loss; or retrying automatically, which hides the problem and adds load.

**To discuss**: an author removed from the project at the very moment they comment. Is it serious? The answer decides how large the aggregate should be.
