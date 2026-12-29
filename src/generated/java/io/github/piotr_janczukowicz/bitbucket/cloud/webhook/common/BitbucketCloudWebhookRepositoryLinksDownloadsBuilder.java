package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepositoryLinksDownloadsBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookRepositoryLinksDownloadsBuilder() {}

    public static BitbucketCloudWebhookRepositoryLinksDownloadsBuilder builder() {
        return new BitbucketCloudWebhookRepositoryLinksDownloadsBuilder();
    }

    public static BitbucketCloudWebhookRepositoryLinksDownloadsBuilder builder(final BitbucketCloudWebhookRepositoryLinksDownloads from) {
        return new BitbucketCloudWebhookRepositoryLinksDownloadsBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookRepositoryLinksDownloadsBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksDownloadsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksDownloads build() {
        return new BitbucketCloudWebhookRepositoryLinksDownloads(href, name);
    }
}
