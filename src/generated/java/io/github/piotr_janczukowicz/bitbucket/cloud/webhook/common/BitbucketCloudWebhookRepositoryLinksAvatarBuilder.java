package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepositoryLinksAvatarBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookRepositoryLinksAvatarBuilder() {}

    public static BitbucketCloudWebhookRepositoryLinksAvatarBuilder builder() {
        return new BitbucketCloudWebhookRepositoryLinksAvatarBuilder();
    }

    public static BitbucketCloudWebhookRepositoryLinksAvatarBuilder builder(final BitbucketCloudWebhookRepositoryLinksAvatar from) {
        return new BitbucketCloudWebhookRepositoryLinksAvatarBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookRepositoryLinksAvatarBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksAvatarBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksAvatar build() {
        return new BitbucketCloudWebhookRepositoryLinksAvatar(href, name);
    }
}
