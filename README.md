# SpringBoot DevKit

An early-stage open-source developer toolkit for Spring Boot
REST APIs, designed to reduce repetitive backend code.

## Features

- Standardized generic API responses
- Global request validation error handling
- HTTP request logging with status and execution time
- Spring Boot auto-configuration
- Reusable Maven library packaging
- Executable Spring Boot demo application
- Automated tests and GitHub Actions CI configuration

## Requirements

- Java 21
- Maven
- Spring Boot 3.5.8

## Installation

Clone the repository:

```bash
git clone https://github.com/Azeem9625/springboot-devkit.git
cd springboot-devkit
mvn clean install
```

## Maven Dependency

After installing the library locally, add this dependency
to your Spring Boot project's pom.xml:

```xml
<dependency>
    <groupId>io.github.azeem9625</groupId>
    <artifactId>springboot-devkit</artifactId>
    <version>0.2.0-SNAPSHOT</version>
</dependency>
```

## API Response Example

```java
return ApiResponse.ok("Hello World");
```

Expected JSON response:

```json
{
  "success": true,
  "data": "Hello World"
}
```

## Request Logging

The toolkit logs HTTP methods, response status codes
and request execution time.

Example:

```text
HTTP POST status=200 duration=376ms
HTTP POST status=400 duration=74ms
```

## Testing

```bash
mvn clean test
```

Three automated tests have passed locally.

## Integration Verification

The library has been tested in a separate Spring Boot
consumer application.

Verified locally:

- Successful Maven dependency integration
- Standardized API responses
- HTTP 200 for valid requests
- HTTP 400 for invalid requests
- Automatic request logging

## Roadmap

- Public Maven package distribution
- Configurable request logging
- Rate limiting
- Expanded automated test coverage
- Additional integration examples

## Contributions

Bug reports, feature suggestions and pull requests
are welcome.

## License

MIT License.

## Project Status

Early-stage development. Initial code was created with
AI assistance. Review before production use.