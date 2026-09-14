# Webhook Solution

A small Spring Boot application that demonstrates a webhook registration and
submission flow: it calls a hiring-challenge API to generate a webhook,
extracts the returned access token and webhook URL, and then submits a
query back to that webhook.

## What it does

On startup, `WebhookSolutionApplication` runs a `CommandLineRunner` that:

1. Sends a POST request to `https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA`
   with a name, registration number, and email.
2. Parses the JSON response (via Jackson) to pull out `webhookUrl` and `accessToken`.
3. POSTs a query (`finalQuery`) back to the returned webhook URL, authenticated
   with a Bearer token built from the access token.
4. Prints the webhook URL, access token, and both responses to the console.

## Tech stack

- Java 11
- Spring Boot 2.7 (`spring-boot-starter-web`, `spring-boot-starter-webflux`)
- Jackson (`jackson-databind`) for JSON parsing
- Maven (Maven Wrapper included, plus a bundled `maven.zip`)

## Project structure

```
java/
├── pom.xml                                    # Maven project config
├── mvnw.cmd                                   # Maven wrapper (Windows)
├── maven.zip                                  # Bundled Maven distribution
├── src/main/java/com/example/webhooksolution/
│   └── WebhookSolutionApplication.java        # Application entry point + webhook logic
└── target/                                    # Compiled build output
```

## Running it

From the `java` directory:

```bash
./mvnw.cmd spring-boot:run
```

or, with a local Maven install:

```bash
mvn spring-boot:run
```

The app runs its webhook flow once at startup and exits after printing the
responses to the console — there is no persistent HTTP server or UI.

## Note

The query submitted in `finalQuery` is currently a placeholder (`SELECT 1;`)
rather than a solution to any specific SQL problem returned by the webhook —
swap it out with real logic if you're adapting this for an actual challenge.
