# E3 - Payments

Charges a card through a remote bank gateway, with three attempts on timeout.

**What the team says**: "The network to the bank is unstable, so we added a retry. The errors are gone."
Support, however, is getting complaints from customers charged twice.

Your turn: what do you really know when a call times out?

*`SimulatedGateway`: the first response is lost for any card starting with `SLOW`.*
