# I2 - Batch transfers

A file of transfers is processed every evening. A failed transfer is counted, then the next one is processed.

**What the team says**: "The method is `@Transactional`, so money cannot disappear."
Yet the sum of all balances drops a little every week.

Your turn: money disappears for two separate reasons. Find both.
