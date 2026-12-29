package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookLinkBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookLinkBuilder() {}

    public static BitbucketCloudWebhookLinkBuilder builder() {
        return new BitbucketCloudWebhookLinkBuilder();
    }

    public static BitbucketCloudWebhookLinkBuilder builder(final BitbucketCloudWebhookLink from) {
        return new BitbucketCloudWebhookLinkBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookLinkBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookLinkBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookLink build() {
        return new BitbucketCloudWebhookLink(href, name);
    }
}
