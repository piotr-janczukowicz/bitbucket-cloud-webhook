package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketCloudWebhookCommentResolutionBuilder {

    private String type;
    private BitbucketCloudWebhookAccount user;
    private Instant createdOn;
    private Map<String, Object> additionalProperties;

    private BitbucketCloudWebhookCommentResolutionBuilder() {}

    public static BitbucketCloudWebhookCommentResolutionBuilder builder() {
        return new BitbucketCloudWebhookCommentResolutionBuilder();
    }

    public static BitbucketCloudWebhookCommentResolutionBuilder builder(final BitbucketCloudWebhookCommentResolution from) {
        return new BitbucketCloudWebhookCommentResolutionBuilder()
                .type(from.type())
                .user(from.user())
                .createdOn(from.createdOn())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCloudWebhookCommentResolutionBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookCommentResolutionBuilder user(final BitbucketCloudWebhookAccount user) {
        this.user = user;
        return this;
    }

    public BitbucketCloudWebhookCommentResolutionBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketCloudWebhookCommentResolutionBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCloudWebhookCommentResolution build() {
        return new BitbucketCloudWebhookCommentResolution(type, user, createdOn, additionalProperties);
    }
}
