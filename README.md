# HugoSpring Web Framework

**Author:** [INSERT_AUTHOR_NAME]

**Version:** [INSERT_VERSION_NUMBER]

**Java Version:** 25+

**Status:** [INSERT_PROJECT_STATUS]

---

## Table of Contents

1. [Introduction](#introduction)
2. [Features](#features)
3. [Architecture](#architecture)
4. [Quick Start](#quick-start)
5. [API Reference](#api-reference)
6. [Template Syntax](#template-syntax)
7. [Build & Deployment](#build--deployment)
8. [Contributing](#contributing)
9. [License](#license)

---

## Introduction

HugoSpring is a lightweight, annotation-driven web framework for the JVM, inspired by Spring Web MVC. It provides:

- **Automatic Component Discovery** via classpath scanning with ClassGraph
- **HTTP Routing** with support for path and query parameters
- **Server-Side Template Rendering** using ANTLR-based custom syntax
- **Efficient I/O Handling** leveraging Java 25 Virtual Threads
- **Type-Safe Parameter Binding** with automatic type conversion

[INSERT_ADDITIONAL_INTRODUCTION_TEXT]

---

## Features

### Core Features

| Feature | Status | Details |
|---------|--------|---------|
| **Component Scanning** | ✓ | Auto-discovery of `@HugoController` classes |
| **GET/POST Routing** | ✓ | RESTful-style HTTP method routing |
| **Path Parameters** | ✓ | Dynamic route segments with `{paramName}` syntax |
| **Query Parameters** | ✓ | URL query string parsing |
| **Form Data Handling** | ✓ | `application/x-www-form-urlencoded` support |
| **Template Engine** | ✓ | ANTLR-based with if/for/model property support |
| **Virtual Threads** | ✓ | Efficient concurrent request handling (Java 25) |
| **Comprehensive Logging** | ✓ | SLF4J integration via Logback |

### Annotations

- `@HugoSpringApplication` - Application entry point marker
- `@HugoController(path)` - Marks a class as a controller with base path
- `@HugoGet(path)` - Maps GET request handler method
- `@HugoPost(path)` - Maps POST request handler method
- `@HugoPathParam(name)` - Binds URL path parameter
- `@HugoQuery(name)` - Binds URL query parameter
- `@HugoRequestParam(name)` - Binds form/request body parameter

---

## Architecture

### Package Structure

```
be.kdg.java.hugoSpring/
├── HugoSpring.java                      Entry point: run(Class<?> primarySource)
├── annotations/                         Annotation definitions
│   ├── HugoSpringApplication.java
│   ├── HugoController.java
│   ├── HugoGet.java
│   ├── HugoPost.java
│   ├── HugoPathParam.java
│   ├── HugoQuery.java
│   └── HugoRequestParam.java
├── http/
│   ├── listener/
│   │   └── HttpListener.java            TCP server with virtual thread pooling
│   ├── request/
│   │   ├── HttpRequestReader.java       Parse HTTP requests
│   │   ├── BodyParser.java              Parse form data
│   │   ├── UrlParser.java               Parse URLs and query strings
│   │   └── HttpRequestData.java         Request data container
│   ├── response/
│   │   ├── HttpResponse.java            Response builder (fluent API)
│   │   ├── HttpResponseFormatter.java   Format HTTP protocol
│   │   └── HttpResponseWriter.java      Write bytes to socket
│   ├── handler/
│   │   └── MessageHandler.java          Orchestrate request→response flow
│   ├── enums/
│   │   ├── HttpCode.java                HTTP status codes
│   │   ├── ContentType.java             Content-Type values
│   │   └── HeaderType.java              Common HTTP headers
│   ├── routing/
│   │   ├── RequestRouter.java           Route requests to controllers
│   │   └── ResponseBuilder.java         Build responses with views
│   └── rendering/
│       └── ViewTemplateRenderer.java    ANTLR template engine integration
├── routing/
│   ├── routes/
│   │   ├── Routes.java                  Component scanning and registry
│   │   ├── RouteEntry.java              Single route definition
│   │   └── RouteEntryMatch.java         Matched route with parameters
│   ├── MethodInvoker.java               Reflective method invocation
│   ├── ParameterResolver.java           Bind params to method arguments
│   ├── PathMatcher.java                 Regex-based path matching
│   └── TypeConverter.java               String to target type conversion
└── parser/
    ├── TemplateRenderer.java            ANTLR visitor for templates
    └── generated/                       ANTLR code generation
        ├── HugoSpringLexer.java
        ├── HugoSpringParser.java
        ├── HugoSpringVisitor.java
        └── HugoSpringListener.java
```

### Request Flow Diagram

```
1. Client Request (TCP)
   ↓
2. HttpListener (virtual thread)
   ↓
3. HttpRequestReader → HttpRequestData
   ↓
4. MessageHandler (orchestrator)
   ↓
5. RequestRouter → Routes.findRouteEntryFromPath()
   ↓
6. PathMatcher (regex matching)
   ↓
7. ParameterResolver + TypeConverter
   ↓
8. MethodInvoker (reflection)
   ↓
9. Controller Method Execution
   ↓
10. HttpResponse (builder pattern)
   ↓
11. ViewTemplateRenderer (optional) → TemplateRenderer (ANTLR)
   ↓
12. HttpResponseFormatter → HttpResponseWriter
   ↓
13. Response (TCP bytes)
```

---

## Quick Start

### Step 1: Prerequisites

- Java 25 or higher
- Gradle 8.0+

### Step 2: Create Application Class

```java
package com.example;

import be.kdg.java.hugoSpring.HugoSpring;
import be.kdg.java.hugoSpring.annotations.HugoSpringApplication;

@HugoSpringApplication(port = 8080)
public class MyApplication {
    public static void main(String[] args) throws IOException {
        HugoSpring.run(MyApplication.class, args);
    }
}
```

### Step 3: Create Controller

```java
package com.example.controller;

import be.kdg.java.hugoSpring.annotations.*;
import be.kdg.java.hugoSpring.http.response.HttpResponse;
import be.kdg.java.hugoSpring.http.enums.HttpCode;

@HugoController("/api")
public class ApiController {
    
    @HugoGet("/hello")
    public HttpResponse hello() {
        return HttpResponse.builder()
                .statusCode(HttpCode.OK)
                .body("Hello, World!")
                .build();
    }
    
    @HugoGet("/users/{id}")
    public HttpResponse getUser(@HugoPathParam("id") int userId) {
        return HttpResponse.builder()
                .statusCode(HttpCode.OK)
                .body("User ID: " + userId)
                .build();
    }
}
```

### Step 4: Run Application

```bash
./gradlew run
# Server starts on http://localhost:8080
```

---

## API Reference

### HttpResponse Builder

```java
HttpResponse response = HttpResponse.builder()
        .statusCode(HttpCode.OK)           // Required
        .body("Response body")              // Optional
        .view("viewName")                   // Optional
        .model(dataObject)                  // Optional (with view)
        .header("X-Custom", "value")        // Optional
        .protocolVersion("HTTP/1.1")        // Optional
        .build();
```

### Controller Method Signatures

```java
// Simple GET
@HugoGet("/path")
public HttpResponse methodName() { }

// With path parameter
@HugoGet("/path/{paramName}")
public HttpResponse methodName(@HugoPathParam("paramName") String value) { }

// With query parameter
@HugoGet("/path")
public HttpResponse methodName(@HugoQuery("name") String queryValue) { }

// POST with form data
@HugoPost("/path")
public HttpResponse methodName(@HugoRequestParam("field") String field) { }

// Multiple parameters
@HugoGet("/path/{id}")
public HttpResponse methodName(
        @HugoPathParam("id") int id,
        @HugoQuery("filter") String filter,
        @HugoRequestParam("value") String value) { }
```

### Type Conversion

Supported parameter types with automatic conversion:

- `String` - No conversion
- `int` / `Integer` - Via `Integer.parseInt()`
- `long` / `Long` - Via `Long.parseLong()`
- `double` / `Double` - Via `Double.parseDouble()`
- `float` / `Float` - Via `Float.parseFloat()`
- `boolean` / `Boolean` - Via `Boolean.parseBoolean()`
- `byte` / `Byte` - Via `Byte.parseByte()`
- `short` / `Short` - Via `Short.parseShort()`
- `char` / `Character` - Single character extraction

---

## Template Syntax

### Template Language Overview

HugoSpring uses an ANTLR-based template syntax for server-side rendering.

### Tokens

| Token | Purpose | Example |
|-------|---------|---------|
| `@model` | Access model object | `@model.propertyName` |
| `@varName` | Access loop variable | `@item.name` |
| `@if(...)` | Conditional block | `@if(@model.isActive) { ... }` |
| `@else` | Else branch | `@else { ... }` |
| `@for(x in collection)` | Loop over collection | `@for(item in @model.items) { ... }` |
| `.` | Property access | `.propertyName` |

### Examples

#### Example 1: Simple Property Rendering

```html
<h1>@model.title</h1>
<p>@model.description</p>
```

#### Example 2: Conditional Rendering

```html
@if(@model.isPublished) {
    <span class="published">Published</span>
} @else {
    <span class="draft">Draft</span>
}
```

#### Example 3: Loop with Nested Properties

```html
<ul>
@for(item in @model.items) {
    <li>
        <h3>@item.name</h3>
        <p>@item.description</p>
    </li>
}
</ul>
```

### EBNF Grammar

[INSERT_GRAMMAR_DEFINITION_IF_NEEDED]

---

## Build & Deployment

### Build from Source

```bash
# Clone repository
git clone [INSERT_REPOSITORY_URL]
cd hugo.dor

# Build
./gradlew clean build

# Publish to local Maven
./gradlew publishToMavenLocal
```

### Using HugoSpring as Dependency

Add to your `build.gradle`:

```gradle
repositories {
    mavenLocal()
    mavenCentral()
}

dependencies {
    implementation("be.kdg.java:hugo-spring-framework:[INSERT_VERSION]")
}
```

### Deploy Application

```bash
# Build JAR
./gradlew clean build

# Run
java --enable-preview -jar app.jar

# Or with custom port
java --enable-preview -Dport=9090 -jar app.jar
```

### Docker Deployment

[INSERT_DOCKERFILE_EXAMPLE_IF_APPLICABLE]

---

## Configuration

### Logging Configuration

HugoSpring uses SLF4J with Logback. Configure logging in `src/main/resources/logback.xml`:

[INSERT_LOGBACK_CONFIGURATION_DETAILS]

### Application Properties

[INSERT_CONFIGURATION_OPTIONS]

---

## Advanced Features

### Java 25 Virtual Threads

HugoSpring leverages Java 25's virtual threads for efficient I/O handling:

```java
// HttpListener automatically uses virtual thread pool
// Each request is handled by a lightweight virtual thread
// Enable with: java --enable-preview -jar app.jar
```

### Custom Type Converters

[INSERT_CUSTOM_TYPE_CONVERTER_INSTRUCTIONS_IF_APPLICABLE]

### Error Handling

[INSERT_ERROR_HANDLING_GUIDE]

---

## Contributing

[INSERT_CONTRIBUTION_GUIDELINES]

---

## License

[INSERT_LICENSE_INFORMATION]

---

## Support

- **Documentation:** [INSERT_DOCS_URL]
- **Issue Tracker:** [INSERT_ISSUE_TRACKER_URL]
- **Contact:** [INSERT_CONTACT_EMAIL]

---

**Last Updated:** [INSERT_DATE]

