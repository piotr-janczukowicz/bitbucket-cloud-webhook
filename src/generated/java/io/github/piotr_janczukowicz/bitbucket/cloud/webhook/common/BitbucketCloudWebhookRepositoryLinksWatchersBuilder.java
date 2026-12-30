package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepositoryLinksWatchersBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookRepositoryLinksWatchersBuilder() {}

    public static BitbucketCloudWebhookRepositoryLinksWatchersBuilder builder() {
        return new BitbucketCloudWebhookRepositoryLinksWatchersBuilder();
    }

    public static BitbucketCloudWebhookRepositoryLinksWatchersBuilder builder(final BitbucketCloudWebhookRepositoryLinksWatchers from) {
        return new BitbucketCloudWebhookRepositoryLinksWatchersBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookRepositoryLinksWatchersBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksWatchersBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksWatchers build() {
        return new BitbucketCloudWebhookRepositoryLinksWatchers(href, name);
    }
}
