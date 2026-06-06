# Design Decisions

- Project follows a layered package structure for entity, service, util, exception, and interfaces.
- `BillSummary` is immutable to preserve summary integrity.
- `DataStore<T>` is a generic utility for simple in-memory storage.
- `TestRunner` is intentionally manual and non-JUnit for quick exploration.
