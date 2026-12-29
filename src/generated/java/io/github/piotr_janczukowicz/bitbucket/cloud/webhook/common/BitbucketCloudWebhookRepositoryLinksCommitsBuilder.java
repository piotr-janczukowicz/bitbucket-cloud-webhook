package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepositoryLinksCommitsBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookRepositoryLinksCommitsBuilder() {}

    public static BitbucketCloudWebhookRepositoryLinksCommitsBuilder builder() {
        return new BitbucketCloudWebhookRepositoryLinksCommitsBuilder();
    }

    public static BitbucketCloudWebhookRepositoryLinksCommitsBuilder builder(final BitbucketCloudWebhookRepositoryLinksCommits from) {
        return new BitbucketCloudWebhookRepositoryLinksCommitsBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookRepositoryLinksCommitsBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksCommitsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksCommits build() {
        return new BitbucketCloudWebhookRepositoryLinksCommits(href, name);
    }
}
