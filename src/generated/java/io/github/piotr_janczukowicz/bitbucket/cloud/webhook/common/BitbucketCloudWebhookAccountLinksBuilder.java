package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketCloudWebhookAccountLinksBuilder {

    private BitbucketCloudWebhookLink avatar;
    private Map<String, Object> additionalProperties;

    private BitbucketCloudWebhookAccountLinksBuilder() {}

    public static BitbucketCloudWebhookAccountLinksBuilder builder() {
        return new BitbucketCloudWebhookAccountLinksBuilder();
    }

    public static BitbucketCloudWebhookAccountLinksBuilder builder(final BitbucketCloudWebhookAccountLinks from) {
        return new BitbucketCloudWebhookAccountLinksBuilder()
                .avatar(from.avatar())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCloudWebhookAccountLinksBuilder avatar(final BitbucketCloudWebhookLink avatar) {
        this.avatar = avatar;
        return this;
    }

    public BitbucketCloudWebhookAccountLinksBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCloudWebhookAccountLinks build() {
        return new BitbucketCloudWebhookAccountLinks(avatar, additionalProperties);
    }
}
