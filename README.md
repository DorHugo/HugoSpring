# HugoSpring Web Framework

**Auteur:** Hugo Dor
**Versie:** 1.0-SNAPSHOT

---

## Inleiding

HugoSpring is een eenvoudige, op Spring Web MVC geïnspireerde server-side web framework voor de JVM. Het framework implementeert:
- Component scanning en automatic controller discovery
- HTTP routing met path en query parameters
- Server-side template rendering met een custom syntax (gebaseerd op ANTLR)
- Ondersteuning voor if/for control structures in views

---

## Framework Overzicht

### Ondersteunde Features
- **MVC Pattern** - Controllers, Views, Models
- **HTTP Verbs** - GET en POST
- **Path Parameters** - `@HugoPathParam` voor dynamic routes
- **Query Parameters** - `@HugoQuery` voor query strings
- **Form Data** - POST form submissions met `application/x-www-form-urlencoded`
- **Template Engine** - ANTLR-based parser met:
  - Model property rendering (`@model.propertyName`)
  - Conditional blocks (`@if(...) { ... } @else { ... }`)
  - Iteration (`@for(item in collection) { ... }`)

---

## Architectuur Overzicht

### Pakketstructuur

```
be.kdg.java.hugoSpring/
├── HugoSpring.java                      [Entry point - run(Class<?> source)]
├── annotations/                         [Annotaties voor controllers/routing]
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

1. **HTTP Request Binnenkomst**
    - `HttpListener` accepteert TCP verbinding
    - `HttpRequestReader` parst HTTP headers/body → `HttpRequestData`

2. **Routing**
    - `MessageHandler` roept `RequestRouter` aan
    - `RequestRouter` matched path tegen geregistreerde routes in `Routes`
    - `PathMatcher` matched dynamic segments

3. **Parameter Resolution**
    - `ParameterResolver` bindt path/query/form params aan method argumenten
    - `TypeConverter` converteert strings naar target types (int, boolean, etc.)

4. **Method Execution**
    - `MethodInvoker` roept controller method via reflection aan
    - Controller retourneert `HttpResponse`

5. **View Rendering** (optioneel)
    - Als response een view bevat: `ViewTemplateRenderer` laadt HTML
    - `TemplateRenderer` (ANTLR visitor) parst en rendert template met model
    - Gerenderde HTML wordt in response body gezet

6. **HTTP Response Output**
    - `HttpResponseFormatter` formateert status + headers + body
    - `HttpResponseWriter` stuurt bytes naar client

---

## How to use HugoSpring Web Framework

### 1. Controller Definiëren

```java
@HugoController("/path")
public class ExampleController{}
```
#### With this you're ExampleController registered for routes under /path
#### If any controllers with the same path are found an exception will be thrown!

### 2. Methode Definiëren
#### We are build furhter upon the ExampleController from step 1

```java
@HugoGet("/hello")
public HttpResponse helloWorld() {}
```
#### With this you're registering a GET endpoint at /path/hello
#### If any fullpaths (Controller path + Method path) are found to be the same an exception will be thrown!

### 3. Path Parameters Voorbeeld

```java
@HugoGet("/hello/{name}")
public HttpResponse helloWorld(@HugoPathParam("name") String name) {}
```
#### Here you will define a path parameter by putting them in between curly braces {}
#### The value will be bound to the method parameter annotated with @HugoPathParam with the same name!
#### These will also be parsed to the correct type (int, boolean, etc.) if possible!
####    - Supporter types are String, int/Integer, boolean/Boolean, long/Long, double/Double, float/Float

### 4. Query Parameters Voorbeeld

```java
@HugoGet("/hello}")
public HttpResponse helloWorld(@HugoQuery("name") String name) {}
```
#### Here you will define a query parameter by annotating the method parameter with @HugoQuery with the same name!
#### These will also be parsed to the correct type (int, boolean, etc.) if possible

### 5. POST / Form Data Voorbeeld

```java
@HugoPost("/submit")
public HttpResponse submitForm(@HugoRequestParam("field1") String field1,
                               @HugoRequestParam("field2") int field2) {}
```
#### Here you will define a POST endpoint that accepts form data
#### The form fields will be bound to the method parameters annotated with @HugoRequestParam with the same name!

### 6. Model naar View Doorgeven
But how do the respondse work

```java
return HttpResponse.builder()
        .statusCode(HttpCode.OK)
        .body("Message")
        .model("userName)
        .view("View");
```
#### As seen in all the orbiter method we always use HttpResponse as return type
#### With this you will be able to build you're respond where you will be able to choose a status code, a model, a body,... and ofcourse a view
#### Statuc codes are defined in the HttpCode enum
#### The model object will be accessible in the view template via the @model keyword

### 6. View Template Voorbeeld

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

## Grammatica (EBNF)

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
OTHER : . ;]
```

### Token Overzicht

| Token | Betekenis                                                                            | Voorbeeld |
|-------|--------------------------------------------------------------------------------------|-----------|
| `@model` | With this you can take out you're informatie from passed model                       | `@model.userName` |
| `@varName` | When info get put in another variable this will make sure it will work with new name | `@user.age` |
| `@if` | start a if statement                                                                 | `@if(@model.isActive) { ... }` |
| `@for` | start a for each loop statement                                                      | `@for(item in items) { ... }` |
| `@else` | used for else in if statements                                                       | `@else { ... }` |
| `.` | Property access                                                                      | `.propertyName` |
| `in` | Loop keyword                                                                         | `in collection` |

---

## Compilatie

### Vereisten
- Java 17 of hoger
- Gradle 7.0+

### Build Command

```bash
./gradlew clean build
```

### Build Zonder Tests

```bash
./gradlew clean build -x test
```

### Build Output

```
BUILD SUCCESSFUL
JAR geplaatst in: build/libs/HugoSpring-1.0-SNAPSHOT.jar
```