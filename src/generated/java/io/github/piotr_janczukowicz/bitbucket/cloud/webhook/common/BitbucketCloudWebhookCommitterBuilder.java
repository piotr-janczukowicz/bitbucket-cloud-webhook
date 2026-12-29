package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketCloudWebhookCommitterBuilder {

    private String type;
    private String raw;
    private BitbucketCloudWebhookAccount user;
    private Map<String, Object> additionalProperties;

    private BitbucketCloudWebhookCommitterBuilder() {}

    public static BitbucketCloudWebhookCommitterBuilder builder() {
        return new BitbucketCloudWebhookCommitterBuilder();
    }

    public static BitbucketCloudWebhookCommitterBuilder builder(final BitbucketCloudWebhookCommitter from) {
        return new BitbucketCloudWebhookCommitterBuilder()
                .type(from.type())
                .raw(from.raw())
                .user(from.user())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCloudWebhookCommitterBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookCommitterBuilder raw(final String raw) {
        this.raw = raw;
        return this;
    }

    public BitbucketCloudWebhookCommitterBuilder user(final BitbucketCloudWebhookAccount user) {
        this.user = user;
        return this;
    }

    public BitbucketCloudWebhookCommitterBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCloudWebhookCommitter build() {
        return new BitbucketCloudWebhookCommitter(type, raw, user, additionalProperties);
    }
}
