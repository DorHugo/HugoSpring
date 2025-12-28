# HugoSpring Web Framework

**Name:** Hugo Dor

---
### Build from Source

```bash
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
- Gradle 9.0+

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

## API Reference

### HttpResponse Builder

```java
HttpResponse response = HttpResponse.builder()
        .statusCode(HttpCode.OK)           // Required
        .body("Response body")              // Optional
        .view("viewName")                   // Optional
        .model(dataObject)                  // Optional (with view)
        .header("X-Custom", "value")        // Optional
        .protocolVersion("HTTP/1.1");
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
<h1>@model.getTitle</h1>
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

