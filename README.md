# bitbucket-cloud-webhook

Typed Bitbucket Cloud webhook events for Java 21: a record for every event a repository or workspace webhook can
subscribe to (29 events in 29 families), a decoder, and a receiver that checks the signature before it parses anything.

[![Maven Central](https://img.shields.io/maven-central/v/io.github.piotr-janczukowicz/bitbucket-cloud-webhook)](https://central.sonatype.com/artifact/io.github.piotr-janczukowicz/bitbucket-cloud-webhook)
![Java 21](https://img.shields.io/badge/Java-21-orange.svg)
[![License: MIT](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)
[![Build](https://github.com/piotr-janczukowicz/bitbucket-cloud-webhook/actions/workflows/main.yml/badge.svg)](https://github.com/piotr-janczukowicz/bitbucket-cloud-webhook/actions/workflows/main.yml)
[![Codacy Coverage](https://app.codacy.com/project/badge/Coverage/797dc51793744c19982d1714b26602e8)](https://app.codacy.com/gh/piotr-janczukowicz/bitbucket-cloud-webhook/dashboard?utm_source=gh&utm_medium=referral&utm_content=&utm_campaign=Badge_coverage)
[![Codacy Badge](https://app.codacy.com/project/badge/Grade/797dc51793744c19982d1714b26602e8)](https://app.codacy.com/gh/piotr-janczukowicz/bitbucket-cloud-webhook/dashboard?utm_source=gh&utm_medium=referral&utm_content=&utm_campaign=Badge_grade)

## Why this library

- **Typed.** Every event is a record of one sealed interface, so a `switch` over the decoded event needs no cast.
- **Safe by default.** The receiver checks Bitbucket's signature (`X-Hub-Signature`, HMAC-SHA256 over the raw body) in
  constant time, and a delivery that fails the check is never parsed.
- **Stable when Bitbucket changes.** A new event, enum value or field never fails decoding. A known event that does not
  fit its record (a value has another JSON type, say) is kept as an unknown event with its body and logged at `WARN`;
  `fallbackReason()` says why.
- **Light.** Synchronous, no HTTP client, no dependency on the REST client. Jackson 3 and a few small modules.

## Install

**Requirements:** Java 21. The library is a Java module, `io.github.piotr_janczukowicz.bitbucketcloudwebhook`, and also
works on the class path.

```xml
<dependency>
    <groupId>io.github.piotr-janczukowicz</groupId>
    <artifactId>bitbucket-cloud-webhook</artifactId>
    <version>LATEST_VERSION</version>
</dependency>
```

Replace `LATEST_VERSION` with the newest entry on the
[releases page](https://github.com/piotr-janczukowicz/bitbucket-cloud-webhook/releases). The library is new and not yet proven in
production; see the [Disclaimer](#disclaimer) before relying on it.

## Quick start

Build the receiver once with the webhook's secret (it is thread-safe) and hand it a lookup of the request headers by
name and the raw body of every delivery. The lookup should ignore the case of header names:

```java
BitbucketCloudWebhookReceiver receiver = BitbucketCloudWebhookReceiver.of(secret);

BitbucketCloudWebhookEvent event = receiver.receive(request::header, body);

switch (event) {
    case BitbucketCloudWebhookRepoPushEvent push -> build(push.push());
    case BitbucketCloudWebhookPullrequestCreatedEvent created -> review(created.pullrequest());
    case BitbucketCloudWebhookUnknownEvent unknown -> log(unknown.eventName());
    default -> { }
}
```

`receive` throws `BitbucketCloudWebhookAuthenticationException` for a missing or wrong signature (answer with 401), and
`BitbucketCloudWebhookDecodeException` for a body that is empty, above 25 MiB
(`BitbucketCloudWebhookReceiver.MAX_BODY_BYTES`), not a JSON object or over a JSON limit (answer with 400). Read at most
`MAX_BODY_BYTES + 1` bytes of a request. The body must be the bytes exactly as received: a single changed byte changes
the signature.

To rotate a secret, `BitbucketCloudWebhookReceiver.of(List.of(...))` accepts a verifier for the new and for the old one.
To keep the body and the delivery id next to the typed event, use `receiveDelivery`, which returns a
`BitbucketCloudWebhookDelivery`.

The library is not source-stable: a sync with Bitbucket's documentation can change a component type, rename a record or
add a record to a sealed interface, so end a `switch` over events with a `default`.

## Try it

[`WebhookServerExample`](src/test/java/io/github/piotr_janczukowicz/bitbucket/cloud/webhook/WebhookServerExample.java) is
a complete endpoint on the JDK's own `HttpServer`: it takes `POST /bitbucket/webhook`, lets the receiver verify and decode
the delivery, and prints one line per event. Run its `main` with the environment variable `WEBHOOK_SECRET` set to the
webhook's secret, expose it with a tunnel such as `ngrok http 8080`, and add a webhook in the repository settings with the
tunnel URL plus `/bitbucket/webhook` and the same secret.

## User guide

| Chapter | In short |
|---|---|
| [Receiving Bitbucket Cloud webhooks](docs/guide/webhooks.md) | The receiver, secrets, the decoded types, what never fails and what does, the payload map, stability |
| [Supported events](docs/guide/webhook-events.md) | Every event the library decodes, with its `X-Event-Key` header and its record |
| [Known issues](docs/guide/known-issues.md) | Where the published payloads are wrong or ambiguous, what this library does about it and what you see |

## Disclaimer

Atlassian publishes no schema of its webhook payloads. The records of this library follow the payload documentation and
the schemas of the REST API, so a payload Bitbucket sends can hold fields or values they do not show.

This is an independent project. It is not affiliated with, endorsed by or sponsored by Atlassian; "Bitbucket" and
"Atlassian" are trademarks of Atlassian, used here only to say what the library talks to.

**bitbucket-cloud-webhook is tested with unit tests against payloads that follow the documentation Atlassian publishes. Verify the behavior of any event you depend on before using it in production. This library is new and not yet proven in production.**

## License

[MIT](LICENSE). The sources this library is derived from are named in [THIRD-PARTY-NOTICES.md](THIRD-PARTY-NOTICES.md).
