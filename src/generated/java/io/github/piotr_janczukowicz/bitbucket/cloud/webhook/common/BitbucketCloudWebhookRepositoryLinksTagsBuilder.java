package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepositoryLinksTagsBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookRepositoryLinksTagsBuilder() {}

    public static BitbucketCloudWebhookRepositoryLinksTagsBuilder builder() {
        return new BitbucketCloudWebhookRepositoryLinksTagsBuilder();
    }

    public static BitbucketCloudWebhookRepositoryLinksTagsBuilder builder(final BitbucketCloudWebhookRepositoryLinksTags from) {
        return new BitbucketCloudWebhookRepositoryLinksTagsBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookRepositoryLinksTagsBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksTagsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksTags build() {
        return new BitbucketCloudWebhookRepositoryLinksTags(href, name);
    }
}
