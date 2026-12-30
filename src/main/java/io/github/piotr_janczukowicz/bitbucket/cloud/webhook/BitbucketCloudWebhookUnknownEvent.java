package io.github.piotr_janczukowicz.bitbucket.cloud.webhook;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * A webhook delivery whose event this library version does not know (a new event key, or a missing {@code X-Event-Key}
 * header), or a known event whose body does not fit its record.
 *
 * @param eventName value of the {@code X-Event-Key} header, or {@code null} when there was none
 * @param payload the body as Bitbucket sent it
 */
public record BitbucketCloudWebhookUnknownEvent(@Nullable String eventName, Map<String, Object> payload)
        implements BitbucketCloudWebhookEvent {

    public BitbucketCloudWebhookUnknownEvent {
        requireNonNull(payload, "payload");
    }

    /**
     * Describes the event by its event name and the keys of its payload, with no value, so that logging it does not
     * write the body.
     *
     * @return the description
     */
    @Override
    public String toString() {
        return "BitbucketCloudWebhookUnknownEvent[eventName=" + eventName + ", payloadKeys=" + payload.keySet() + "]";
    }
}
