# B9 - Warehouse

Records goods coming in and going out, and prints an inventory report.

**What the team says**: "`Movement` was only used by `StockService`, so we put it inside." It is now used everywhere.
Someone tried to receive a `Movement` as a JSON body: it never worked, so the controller takes request parameters.

Your turn: why does `ReceivingService` need `StockService` just to describe a delivery? Where should `Movement` live?
