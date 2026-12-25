# E5 - Customer records

Version 2 renames `full_name` to `name`, adds a mandatory email and drops the phone number, which is no longer needed.

**Production context**: 4 million customers, 3 instances updated one at a time, with no downtime.
Rolling back to version 1 must remain possible.

**What the team says**: "The migrations pass in CI, we ship on Friday."

Your turn: walk through the release minute by minute. What happens?
