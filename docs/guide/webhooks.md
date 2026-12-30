# Receiving Bitbucket Cloud webhooks

This guide covers the receiver, the decoded types, and what happens with events this library version does not know. The
list of events is in [webhook-events.md](webhook-events.md), and the places where the types are looser than the data in
[known-issues.md](known-issues.md).

## Receive a delivery

Bitbucket Cloud signs the deliveries of a hook that has a secret: `X-Hub-Signature` is `sha256=` and the hex
HMAC-SHA256 of the raw body. The receiver requires it, so give every hook a secret.

Build the receiver once (it is thread-safe) and hand over the request headers by name and the raw body:

```java
BitbucketCloudWebhookReceiver receiver = BitbucketCloudWebhookReceiver.of(secret);

BitbucketCloudWebhookEvent event = receiver.receive(request::header, body);
```

`body` must be the bytes exactly as received: a single changed byte changes the signature. The receiver checks the
delivery first and throws `BitbucketCloudWebhookAuthenticationException` when the signature is missing or wrong, without
parsing the body. Answer such a request with 401.

The receiver refuses a body above `BitbucketCloudWebhookReceiver.MAX_BODY_BYTES` (25 MiB), but it takes the body as an
array, so the whole body is in memory by then. Cap the read of the request: read at most `MAX_BODY_BYTES + 1` bytes and
answer 413 or 400 when the body is longer than `MAX_BODY_BYTES`. The `InputStream` overloads do that themselves.

`WebhookServerExample` in the test sources is a runnable endpoint on the loopback address. It reads the secret from
`WEBHOOK_SECRET`.

To rotate a secret, accept both for a while:

```java
BitbucketCloudWebhookReceiver receiver = BitbucketCloudWebhookReceiver.of(List.of(
        BitbucketCloudWebhookVerifier.of(newSecret),
        BitbucketCloudWebhookVerifier.of(oldSecret)));
```

The signature covers the body alone. The event key and the request id are not proven, and there is no timestamp, so a
captured delivery passes for as long as the secret does. `receiveDelivery` keeps the body as a map and the delivery id
(`X-Request-UUID`, the UUID of the request). Bitbucket numbers its attempts to send a payload in
`X-Attempt-Number` and does not say whether they share the request id.

If you verify somewhere else, use the two parts alone:
`BitbucketCloudWebhookVerifier.of(secret).isValid(request::header, body)` and
`BitbucketCloudWebhookDecoder.create().decode(eventKey, body)`.

## The decoded types

The `X-Event-Key` header names the event, and each key has one record, named after it: `repo:push` is
`BitbucketCloudWebhookRepoPushEvent`, `pullrequest:comment_created` is
`BitbucketCloudWebhookPullrequestCommentCreatedEvent`. All of them are `BitbucketCloudWebhookEvent`, a sealed
interface, so a `switch` over it needs no cast:

```java
switch (event) {
    case BitbucketCloudWebhookRepoPushEvent push -> build(push.push());
    case BitbucketCloudWebhookPullrequestCreatedEvent created -> review(created.pullrequest());
    default -> { }
}
```

A record has the fields of the event, named in camelCase (`changes_request` is `changesRequest()`). The fields of an
event are `@Nullable`. The entities inside, such as the repository, the pull request or the account of the actor, follow
Bitbucket's REST schemas, which require a few properties (`type`, for one). A time is an `Instant`. Enum fields are enums
with an `UNRECOGNIZED` constant for a value added later.

An account is a `BitbucketCloudWebhookAccount`, a sealed interface told apart by `type`, with an unknown record for a
type this version does not know.

## What never fails

- **An event this version does not know**: `BitbucketCloudWebhookUnknownEvent(eventName, payload)`; `payload` is the body
  as a map. The header is compared exactly; a missing header gives this type too.
- **Fields it does not know**: ignored, or kept in `additionalProperties()` where the schema allows extra properties.
- **Enum values it does not know**: `UNRECOGNIZED`.
- **A known event that does not fit its record**: a value of another JSON type than the record has, or a required
  property that is missing. It becomes `BitbucketCloudWebhookUnknownEvent` with the whole body as `payload`. The decoder
  logs it at `WARN` (event, failing property, never the body), and `decodeDelivery(...).fallbackReason()` is non-`null`
  for it and `null` for a genuinely new event.

## What does fail

`BitbucketCloudWebhookDecodeException` (unchecked) when the body of a delivery is empty, larger than 25 MiB, not a JSON
object, or over a JSON limit such as the nesting depth. It carries `eventName()`, has no cause, and its message never
contains the body.

## What the payload map holds

`payload` is read without types: integers are `Integer`, `Long` or `BigInteger` by size, decimals are `Double`, and
nested objects and arrays are unmodifiable, as the top-level map is.

## Stability

The records follow the payloads Bitbucket documents and the schemas of its REST API, so a sync can change a component
type, rename a record or add a record to a sealed interface. A `switch` over events should end with a `default` case. A
field Bitbucket adds is ignored by the record, or kept in `additionalProperties()`, and it is in the payload map in
either case.
