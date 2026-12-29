package io.github.piotr_janczukowicz.bitbucket.cloud.webhook;

import io.github.piotr_janczukowicz.webhook.internal.DecodedDelivery;
import io.github.piotr_janczukowicz.webhook.internal.WebhookDecoding;
import io.github.piotr_janczukowicz.webhook.internal.WebhookReceiving;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Receives a Bitbucket Cloud webhook delivery: checks {@code X-Hub-Signature} against the raw body, then decodes it. A
 * delivery that fails the check is never parsed, and a body above 25 MiB is refused before any check.
 *
 * <pre>{@code
 * BitbucketCloudWebhookReceiver receiver = BitbucketCloudWebhookReceiver.of(secret);
 * BitbucketCloudWebhookEvent event = receiver.receive(request::header, request.readBody());
 * }</pre>
 *
 * <p>The signature covers the body alone: the event key and the request id are not proven, and a captured delivery
 * stays valid for as long as the secret does.
 *
 * <p>The receiver is thread-safe; build it once and share it.
 */
public final class BitbucketCloudWebhookReceiver {

    /**
     * The largest body, in bytes, that the receiver accepts; a larger one fails with a
     * {@link BitbucketCloudWebhookDecodeException} before any check. A server that reads the request itself should read
     * at most {@code MAX_BODY_BYTES + 1} bytes and refuse a longer body.
     */
    public static final int MAX_BODY_BYTES = WebhookDecoding.MAX_BODY_BYTES;

    static final String EVENT_HEADER = "X-Event-Key";
    static final String REQUEST_ID_HEADER = "X-Request-UUID";

    private static final List<String> DELIVERY_ID_HEADERS = List.of(REQUEST_ID_HEADER);
    private static final Logger LOG = LoggerFactory.getLogger(BitbucketCloudWebhookReceiver.class);

    private final WebhookReceiving<BitbucketCloudWebhookVerifier, BitbucketCloudWebhookEvent> receiving;

    private BitbucketCloudWebhookReceiver(final List<BitbucketCloudWebhookVerifier> verifiers) {
        this.receiving = new WebhookReceiving<>(
                BitbucketCloudWebhookDecoder.decoding(),
                EVENT_HEADER,
                DELIVERY_ID_HEADERS,
                verifiers,
                BitbucketCloudWebhookVerifier::verdict,
                BitbucketCloudWebhookAuthenticationException::new,
                LOG);
    }

    /**
     * A receiver of the deliveries signed with {@code secret}.
     *
     * @param secret the secret of the hook
     * @return the receiver
     * @throws NullPointerException if {@code secret} is {@code null}
     * @throws IllegalArgumentException if {@code secret} is empty
     */
    public static BitbucketCloudWebhookReceiver of(final String secret) {
        return new BitbucketCloudWebhookReceiver(List.of(BitbucketCloudWebhookVerifier.of(secret)));
    }

    /**
     * A receiver that accepts a delivery any of the verifiers accepts, such as while a secret is rotated.
     *
     * @param verifiers the verifiers, at least one; the list is copied
     * @return the receiver
     * @throws NullPointerException if {@code verifiers} or one of them is {@code null}
     * @throws IllegalArgumentException if {@code verifiers} is empty
     */
    public static BitbucketCloudWebhookReceiver of(final List<BitbucketCloudWebhookVerifier> verifiers) {
        return new BitbucketCloudWebhookReceiver(verifiers);
    }

    /**
     * Verifies and decodes one delivery.
     *
     * @param header the value of a request header by its name, as Bitbucket documents it, or {@code null} when absent;
     *     the lookup decides whether names compare without regard to case
     * @param body the raw request body, exactly as received
     * @return the typed event, or an unknown event
     * @throws NullPointerException if an argument is {@code null}
     * @throws BitbucketCloudWebhookAuthenticationException if no verifier accepts the delivery
     * @throws BitbucketCloudWebhookDecodeException if the body is above 25 MiB or cannot be decoded
     */
    public BitbucketCloudWebhookEvent receive(final Function<String, @Nullable String> header, final byte[] body) {
        return receiving.receive(header, body).event();
    }

    /**
     * Reads one delivery from {@code body}, then verifies and decodes it as {@link #receive(Function, byte[])} does.
     * The read stops at the first byte above 25 MiB.
     *
     * @param header the value of a request header by its name, or {@code null} when absent
     * @param body the raw request body; read to its end and not closed
     * @return the typed event, or an unknown event
     * @throws NullPointerException if an argument is {@code null}
     * @throws IOException if reading the body fails
     * @throws BitbucketCloudWebhookAuthenticationException if no verifier accepts the delivery
     * @throws BitbucketCloudWebhookDecodeException if the body is above 25 MiB or cannot be decoded
     */
    public BitbucketCloudWebhookEvent receive(final Function<String, @Nullable String> header, final InputStream body)
            throws IOException {
        return receiving.receive(header, body).event();
    }

    /**
     * Verifies and decodes one delivery, and keeps its body and its request id next to the typed event.
     *
     * @param header the value of a request header by its name, or {@code null} when absent
     * @param body the raw request body, exactly as received
     * @return the typed event with the body as a map
     * @throws NullPointerException if an argument is {@code null}
     * @throws BitbucketCloudWebhookAuthenticationException if no verifier accepts the delivery
     * @throws BitbucketCloudWebhookDecodeException if the body is above 25 MiB or cannot be decoded
     */
    public BitbucketCloudWebhookDelivery receiveDelivery(
            final Function<String, @Nullable String> header, final byte[] body) {
        return delivery(header, receiving.receive(header, body));
    }

    /**
     * Reads one delivery from {@code body} as {@link #receive(Function, InputStream)} does, and keeps its body and its
     * request id next to the typed event.
     *
     * @param header the value of a request header by its name, or {@code null} when absent
     * @param body the raw request body; read to its end and not closed
     * @return the typed event with the body as a map
     * @throws NullPointerException if an argument is {@code null}
     * @throws IOException if reading the body fails
     * @throws BitbucketCloudWebhookAuthenticationException if no verifier accepts the delivery
     * @throws BitbucketCloudWebhookDecodeException if the body is above 25 MiB or cannot be decoded
     */
    public BitbucketCloudWebhookDelivery receiveDelivery(
            final Function<String, @Nullable String> header, final InputStream body) throws IOException {
        return delivery(header, receiving.receive(header, body));
    }

    private BitbucketCloudWebhookDelivery delivery(
            final Function<String, @Nullable String> header,
            final DecodedDelivery<BitbucketCloudWebhookEvent> decoded) {
        return new BitbucketCloudWebhookDelivery(
                decoded.eventName(),
                receiving.deliveryId(header),
                decoded.event(),
                decoded.payload(),
                decoded.fallbackReason());
    }
}
