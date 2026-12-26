# SpringBoot DevKit

Early-stage REST API starter example with typed success responses and validation errors. Not yet a published reusable library.

## Run
Requires Java 21 and Maven. Run `mvn test` then `mvn spring-boot:run`. GET `/api/health`; POST `/api/greet` with JSON `{"name":"Ada"}`. Blank names return HTTP 400.

## Roadmap
Reusable starter packaging, request logging, rate limiting, more tests and documentation. Contributions and feedback welcome. Initial code generated with AI assistance; review before production use.
