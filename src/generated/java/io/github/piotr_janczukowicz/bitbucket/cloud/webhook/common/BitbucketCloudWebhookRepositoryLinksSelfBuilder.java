package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepositoryLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookRepositoryLinksSelfBuilder() {}

    public static BitbucketCloudWebhookRepositoryLinksSelfBuilder builder() {
        return new BitbucketCloudWebhookRepositoryLinksSelfBuilder();
    }

    public static BitbucketCloudWebhookRepositoryLinksSelfBuilder builder(final BitbucketCloudWebhookRepositoryLinksSelf from) {
        return new BitbucketCloudWebhookRepositoryLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookRepositoryLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksSelf build() {
        return new BitbucketCloudWebhookRepositoryLinksSelf(href, name);
    }
}
