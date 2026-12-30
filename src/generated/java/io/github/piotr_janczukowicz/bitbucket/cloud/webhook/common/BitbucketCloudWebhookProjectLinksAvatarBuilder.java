package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookProjectLinksAvatarBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookProjectLinksAvatarBuilder() {}

    public static BitbucketCloudWebhookProjectLinksAvatarBuilder builder() {
        return new BitbucketCloudWebhookProjectLinksAvatarBuilder();
    }

    public static BitbucketCloudWebhookProjectLinksAvatarBuilder builder(final BitbucketCloudWebhookProjectLinksAvatar from) {
        return new BitbucketCloudWebhookProjectLinksAvatarBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookProjectLinksAvatarBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookProjectLinksAvatarBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookProjectLinksAvatar build() {
        return new BitbucketCloudWebhookProjectLinksAvatar(href, name);
    }
}
