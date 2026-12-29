package io.github.piotr_janczukowicz.bitbucket.cloud.webhook;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * A decoded webhook delivery together with its body as Bitbucket sent it. The typed event is one-way: it keeps no raw
 * value of an unknown enum constant. Keep the delivery, not the event, to queue or forward what was received.
 *
 * @param eventName value of the {@code X-Event-Key} header, or {@code null} when there was none
 * @param deliveryId value of the {@code X-Request-UUID} header, the UUID of the request, or {@code null} when the
 *     delivery carries none or was decoded without its headers. No signature covers it
 * @param event the typed event, or an unknown event
 * @param payload the body as a map, with every field and enum value untouched
 * @param fallbackReason why a known event was kept as an unknown one (the failing property and why, never the body), or
 *     {@code null} when the event decoded as its own record; a genuinely new event has none
 */
public record BitbucketCloudWebhookDelivery(
        @Nullable String eventName,
        @Nullable String deliveryId,
        BitbucketCloudWebhookEvent event,
        Map<String, Object> payload,
        @Nullable String fallbackReason) {

    public BitbucketCloudWebhookDelivery {
        requireNonNull(event, "event");
        requireNonNull(payload, "payload");
    }

    /**
     * Describes the delivery by its event name and the keys of its payload, with no value, so that logging it does not
     * write the body.
     *
     * @return the description
     */
    @Override
    public String toString() {
        return "BitbucketCloudWebhookDelivery[eventName=" + eventName + ", payloadKeys=" + payload.keySet() + "]";
    }
}
