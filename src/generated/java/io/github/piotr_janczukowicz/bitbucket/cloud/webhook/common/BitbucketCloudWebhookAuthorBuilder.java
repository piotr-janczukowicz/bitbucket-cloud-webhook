package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketCloudWebhookAuthorBuilder {

    private String type;
    private String raw;
    private BitbucketCloudWebhookAccount user;
    private Map<String, Object> additionalProperties;

    private BitbucketCloudWebhookAuthorBuilder() {}

    public static BitbucketCloudWebhookAuthorBuilder builder() {
        return new BitbucketCloudWebhookAuthorBuilder();
    }

    public static BitbucketCloudWebhookAuthorBuilder builder(final BitbucketCloudWebhookAuthor from) {
        return new BitbucketCloudWebhookAuthorBuilder()
                .type(from.type())
                .raw(from.raw())
                .user(from.user())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCloudWebhookAuthorBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookAuthorBuilder raw(final String raw) {
        this.raw = raw;
        return this;
    }

    public BitbucketCloudWebhookAuthorBuilder user(final BitbucketCloudWebhookAccount user) {
        this.user = user;
        return this;
    }

    public BitbucketCloudWebhookAuthorBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCloudWebhookAuthor build() {
        return new BitbucketCloudWebhookAuthor(type, raw, user, additionalProperties);
    }
}
