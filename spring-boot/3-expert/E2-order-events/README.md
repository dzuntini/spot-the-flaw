# E2 - Orders and events

Placing an order publishes an `OrderCreated` message, consumed by the logistics service (another application).

**What the team says**: "Logistics prepares parcels for orders that don't exist on our side.
And sometimes it's the other way round. We suspect the broker."

Your turn: is the broker to blame? Which guarantee is missing?

*The broker is simulated in memory; treat it as a remote Kafka or RabbitMQ.*
