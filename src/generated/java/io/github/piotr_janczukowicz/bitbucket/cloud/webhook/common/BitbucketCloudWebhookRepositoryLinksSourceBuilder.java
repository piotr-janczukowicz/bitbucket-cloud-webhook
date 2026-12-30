package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepositoryLinksSourceBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookRepositoryLinksSourceBuilder() {}

    public static BitbucketCloudWebhookRepositoryLinksSourceBuilder builder() {
        return new BitbucketCloudWebhookRepositoryLinksSourceBuilder();
    }

    public static BitbucketCloudWebhookRepositoryLinksSourceBuilder builder(final BitbucketCloudWebhookRepositoryLinksSource from) {
        return new BitbucketCloudWebhookRepositoryLinksSourceBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookRepositoryLinksSourceBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksSourceBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksSource build() {
        return new BitbucketCloudWebhookRepositoryLinksSource(href, name);
    }
}
