package io.github.piotr_janczukowicz.bitbucket.cloud.webhook;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.json.BitbucketCloudWebhookJsonMappers;
import io.github.piotr_janczukowicz.webhook.internal.DecodedDelivery;
import io.github.piotr_janczukowicz.webhook.internal.WebhookDecoding;
import io.github.piotr_janczukowicz.webhook.internal.WebhookVendor;
import org.jspecify.annotations.Nullable;
import org.slf4j.LoggerFactory;

/**
 * Turns a webhook delivery (the {@code X-Event-Key} header and the raw body) into a typed event.
 *
 * <p>The header names the event and picks its record; it is compared exactly. An event this library version does not
 * know decodes to {@link BitbucketCloudWebhookUnknownEvent}, which carries the body as a map. So does a known event
 * whose body does not fit its record, such as a value of another JSON type than the record has: it is logged at
 * {@code WARN} (event, the failing property and why, never the body) and {@link #decodeDelivery} reports it in
 * {@link BitbucketCloudWebhookDelivery#fallbackReason()}. Only a body that is empty, larger than 25 MiB, not a JSON
 * object, or over a JSON limit (such as the nesting depth) throws {@link BitbucketCloudWebhookDecodeException}.
 *
 * <p>The decoder is thread-safe; build it once and share it.
 */
public final class BitbucketCloudWebhookDecoder {

    private final WebhookDecoding<BitbucketCloudWebhookEvent> decoding;

    private BitbucketCloudWebhookDecoder(final WebhookDecoding<BitbucketCloudWebhookEvent> decoding) {
        this.decoding = decoding;
    }

    /**
     * Creates a decoder.
     *
     * @return a decoder that shares the webhook mapper
     */
    public static BitbucketCloudWebhookDecoder create() {
        return new BitbucketCloudWebhookDecoder(decoding());
    }

    /**
     * Decodes one delivery.
     *
     * @param eventHeader value of the {@code X-Event-Key} header, or {@code null}
     * @param body the raw request body
     * @return the typed event, or an unknown event
     * @throws NullPointerException if {@code body} is {@code null}
     * @throws BitbucketCloudWebhookDecodeException if the body is empty, too large, not a JSON object, or over a JSON
     *     limit
     */
    public BitbucketCloudWebhookEvent decode(final @Nullable String eventHeader, final byte[] body) {
        return decoding.decode(eventHeader, body).event();
    }

    /**
     * Decodes one delivery and keeps its body next to the typed event, for a service that queues or forwards what it
     * received.
     *
     * @param eventHeader value of the {@code X-Event-Key} header, or {@code null}
     * @param body the raw request body
     * @return the typed event with the body as a map and no delivery id
     * @throws NullPointerException if {@code body} is {@code null}
     * @throws BitbucketCloudWebhookDecodeException if the body is empty, too large, not a JSON object, or over a JSON
     *     limit
     */
    public BitbucketCloudWebhookDelivery decodeDelivery(final @Nullable String eventHeader, final byte[] body) {
        final DecodedDelivery<BitbucketCloudWebhookEvent> decoded = decoding.decode(eventHeader, body);
        return new BitbucketCloudWebhookDelivery(
                eventHeader, null, decoded.event(), decoded.payload(), decoded.fallbackReason());
    }

    static WebhookDecoding<BitbucketCloudWebhookEvent> decoding() {
        final WebhookVendor<BitbucketCloudWebhookEvent> vendor = new WebhookVendor<>(
                BitbucketCloudWebhookUnknownEvent::new,
                BitbucketCloudWebhookDecodeException::new,
                LoggerFactory.getLogger(BitbucketCloudWebhookDecoder.class));
        return new WebhookDecoding<>(
                BitbucketCloudWebhookJsonMappers.defaults(),
                BitbucketCloudWebhookFamilies.BY_EVENT,
                vendor,
                WebhookDecoding.MAX_BODY_BYTES);
    }
}
