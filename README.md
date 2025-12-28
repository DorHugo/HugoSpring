# HugoSpring Web Framework

**Author:** Hugo Dor

**Version:** 1.0-SNAPSHOT

---

## Introduction

HugoSpring is a simple server-side web framework for the JVM, inspired by Spring Web MVC. The framework implements:

* Component scanning and automatic controller discovery
* HTTP routing with path and query parameters
* Server-side template rendering with a custom syntax (based on ANTLR)
* Support for if/for control structures in views

---

## Framework Overview

### Supported Features

* **MVC Pattern** - Controllers, Views, Models
* **HTTP Verbs** - GET and POST
* **Path Parameters** - `@HugoPathParam` for dynamic routes
* **Query Parameters** - `@HugoQuery` for query strings
* **Form Data** - POST form submissions with `application/x-www-form-urlencoded`
* **Template Engine** - ANTLR-based parser with:
* Model property rendering (`@model.propertyName`)
* Conditional blocks (`@if(...) { ... } @else { ... }`)
* Iteration (`@for(item in collection) { ... }`)



---

## Architecture Overview

### Package Structure

```
be.kdg.java.hugoSpring/
├── HugoSpring.java                      [Entry point - run(Class<?> source)]
├── annotations/                         [Annotations for controllers/routing]
│   ├── @HugoSpringApplication
│   ├── @HugoController
│   ├── @HugoGet / @HugoPost
│   ├── @HugoPathParam / @HugoQuery / @HugoRequestParam
├── http/
│   ├── listener/
│   │   └── HttpListener.java            [TCP Socket listener]
│   ├── request/
│   │   ├── HttpRequestReader.java       [Parse HTTP requests]
│   │   ├── BodyParser.java              [Parse form data]
│   │   └── UrlParser.java               [Parse path/query params]
│   ├── response/
│   │   ├── HttpResponse.java            [Response builder]
│   │   ├── HttpResponseFormatter.java   [Format HTTP response]
│   │   └── HttpResponseWriter.java      [Write to socket]
│   ├── handler/
│   │   └── MessageHandler.java          [Orchestrate request→response]
│   ├── rendering/
│   │   └── ViewTemplateRenderer.java    [ANTLR template rendering]
│   ├── routing/
│   │   ├── RequestRouter.java           [Route requests to controllers]
│   │   └── ResponseBuilder.java         [Build HTTP responses]
├── routing/
│   ├── routes/
│   │   ├── Routes.java                  [Component scan + route registry]
│   │   ├── RouteEntry.java              [Single route definition]
│   │   └── RouteEntryMatch.java         [Matched route + params]
│   ├── MethodInvoker.java               [Reflective method invocation]
│   ├── ParameterResolver.java           [Bind params to method args]
│   ├── PathMatcher.java                 [Regex path matching]
│   └── TypeConverter.java               [Convert string params to target types]
├── parser/
│   ├── TemplateRenderer.java            [ANTLR visitor for views]
│   └── generated/                       [ANTLR generated classes]
│       ├── BasicJavaLexer.java
│       ├── BasicJavaParser.java
│       └── [BasicJavaVisitor, etc.]

```

### Dataflow

1. **Incoming HTTP Request**
* `HttpListener` accepts TCP connection
* `HttpRequestReader` parses HTTP headers/body → `HttpRequestData`


2. **Routing**
* `MessageHandler` invokes `RequestRouter`
* `RequestRouter` matches path against registered routes in `Routes`
* `PathMatcher` matches dynamic segments


3. **Parameter Resolution**
* `ParameterResolver` binds path/query/form params to method arguments
* `TypeConverter` converts strings to target types (int, boolean, etc.)


4. **Method Execution**
* `MethodInvoker` invokes controller method via reflection
* Controller returns `HttpResponse`


5. **View Rendering** (optional)
* If response contains a view: `ViewTemplateRenderer` loads HTML
* `TemplateRenderer` (ANTLR visitor) parses and renders template with model
* Rendered HTML is placed in the response body


6. **HTTP Response Output**
* `HttpResponseFormatter` formats status + headers + body
* `HttpResponseWriter` sends bytes to client



---

## How to use HugoSpring Web Framework

### 1. Defining a Controller

```java
@HugoController("/path")
public class ExampleController{}

```

#### With this your ExampleController is registered for routes under /path

#### If any controllers with the same path are found an exception will be thrown!

### 2. Defining a Method

#### We are building further upon the ExampleController from step 1

```java
@HugoGet("/hello")
public HttpResponse helloWorld() {}

```

#### With this you're registering a GET endpoint at /path/hello

#### If any fullpaths (Controller path + Method path) are found to be the same an exception will be thrown!

### 3. Path Parameters Example

```java
@HugoGet("/hello/{name}")
public HttpResponse helloWorld(@HugoPathParam("name") String name) {}

```

#### Here you will define a path parameter by putting them in between curly braces {}

#### The value will be bound to the method parameter annotated with @HugoPathParam with the same name!

#### These will also be parsed to the correct type (int, boolean, etc.) if possible!

#### - Supported types are String, int/Integer, boolean/Boolean, long/Long, double/Double, float/Float

### 4. Query Parameters Example

```java
@HugoGet("/hello")
public HttpResponse helloWorld(@HugoQuery("name") String name) {}

```

#### Here you will define a query parameter by annotating the method parameter with @HugoQuery with the same name!

#### These will also be parsed to the correct type (int, boolean, etc.) if possible

### 5. POST / Form Data Example

```java
@HugoPost("/submit")
public HttpResponse submitForm(@HugoRequestParam("field1") String field1,
                               @HugoRequestParam("field2") int field2) {}

```

#### Here you will define a POST endpoint that accepts form data

#### The form fields will be bound to the method parameters annotated with @HugoRequestParam with the same name!

### 6. Passing Model to View

But how do the responses work?

```java
return HttpResponse.builder()
        .statusCode(HttpCode.OK)
        .body("Message")
        .model("userName")
        .view("View");

```

#### As seen in all the controller methods we always use HttpResponse as return type

#### With this you will be able to build your response where you will be able to choose a status code, a model, a body,... and of course a view

#### Status codes are defined in the HttpCode enum

#### The model object will be accessible in the view template via the @model keyword

### 6. View Template Example

```html
    @for (game in @model) {
        <div>
            <div class="game-id">ID: @game.id</div>
            <h1>@game.title</h1>
            <p>@game.description</p>
        </div>
        @if (@game.published) {
            PUBLISHED
        } @else {
            DRAFT
        }
    }

```

**Expected Output:**

```html
 <div>
    <div class="game-id">ID: 1</div>
    <h1>Trackmania nations forever</h1>
    <p>Real time racing game</p>
</div>
DRAFT

<div>
    <div class="game-id">ID: 2</div>
    <h1>Fortnite</h1>
    <p>Cartoon battle royale with building</p>
</div>
PUBLISHED

```

---

## Grammar (EBNF)

The template engine ANTLR grammar is defined as follows:

```ebnf
grammar HugoSpringTemplate;

template : (expr | ifStatement | forStatement | text)* ;

expr
    : (MODEL | VAR_REF) DOT ID  #ModelProperty
    | (MODEL | VAR_REF)         #ModelBase
    ;

ifStatement
    : IF WS? LPAREN WS? expr WS? RPAREN WS? LBRACE template RBRACE (WS? ELSE WS? LBRACE template RBRACE)?
    ;

forStatement
    : FOR WS? LPAREN WS? ID WS+ IN WS+ expr WS? RPAREN WS? LBRACE template RBRACE
    ;

text
    : (ID | WS | OTHER | DOT | LPAREN | RPAREN | LBRACE | RBRACE)+
    ;

MODEL : '@model' ;
IF    : '@if' ;
FOR   : '@for' ;
IN    : 'in' ;
ELSE : '@else' ;

VAR_REF : '@' [a-zA-Z_][a-zA-Z0-9_]* ;

LPAREN : '(' ;
RPAREN : ')' ;
LBRACE : '{' ;
RBRACE : '}' ;
DOT    : '.' ;

ID    : [a-zA-Z_][a-zA-Z0-9_]* ;
WS    : [ \t\r\n]+ ;
OTHER : . ;

```

### Token Overview

| Token | Meaning | Example |
| --- | --- | --- |
| `@model` | Use this to extract information from the passed model | `@model.userName` |
| `@varName` | When info is put into another variable, this ensures it works with the new name | `@user.age` |
| `@if` | Start an if statement | `@if(@model.isActive) { ... }` |
| `@for` | Start a for-each loop statement | `@for(item in items) { ... }` |
| `@else` | Used for else in if statements | `@else { ... }` |
| `.` | Property access | `.propertyName` |
| `in` | Loop keyword | `in collection` |

---

## Compilation

### Requirements

* Java 17 or higher
* Gradle 7.0+

### Build Command

```bash
./gradlew clean publishToMavenLocal

```

### Build Output

```
BUILD SUCCESSFUL
Artifact published to : ~/.m2/repository/be/hugo/HugoSpring/1.0-SNAPSHOT/

```

---

### 2. Configure your Project

Open the `build.gradle` of your **Demo project** and add `mavenLocal()`:

```gradle
repositories {
    mavenLocal()   
    mavenCentral()
}

```

### 3. Add the Dependency

```gradle
dependencies {
    implementation("be.kdg.java:hugo-spring-framework:1.0-SNAPSHOT")
}

```