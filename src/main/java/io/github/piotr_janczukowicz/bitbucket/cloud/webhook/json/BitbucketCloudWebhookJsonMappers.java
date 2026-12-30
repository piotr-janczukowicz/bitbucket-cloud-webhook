package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.json;

import io.github.piotr_janczukowicz.webhook.internal.WebhookJsonMappers;
import java.util.List;
import tools.jackson.databind.json.JsonMapper;

/**
 * The mapper that reads Bitbucket Cloud's webhook JSON, as {@link WebhookJsonMappers} builds it: times are ISO 8601.
 */
public final class BitbucketCloudWebhookJsonMappers {

    private static final JsonMapper DEFAULTS = WebhookJsonMappers.create(List.of());

    private BitbucketCloudWebhookJsonMappers() {
        throw new UnsupportedOperationException("Utility class");
    }

    /**
     * The shared mapper; it is thread-safe and not to be reconfigured.
     *
     * @return the mapper for webhook payloads
     */
    public static JsonMapper defaults() {
        return DEFAULTS;
    }
}
