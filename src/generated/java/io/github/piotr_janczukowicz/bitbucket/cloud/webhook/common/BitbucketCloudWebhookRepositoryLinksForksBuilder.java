package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepositoryLinksForksBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookRepositoryLinksForksBuilder() {}

    public static BitbucketCloudWebhookRepositoryLinksForksBuilder builder() {
        return new BitbucketCloudWebhookRepositoryLinksForksBuilder();
    }

    public static BitbucketCloudWebhookRepositoryLinksForksBuilder builder(final BitbucketCloudWebhookRepositoryLinksForks from) {
        return new BitbucketCloudWebhookRepositoryLinksForksBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookRepositoryLinksForksBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksForksBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksForks build() {
        return new BitbucketCloudWebhookRepositoryLinksForks(href, name);
    }
}
