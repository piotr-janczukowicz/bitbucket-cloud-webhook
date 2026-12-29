package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookProjectLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookProjectLinksSelfBuilder() {}

    public static BitbucketCloudWebhookProjectLinksSelfBuilder builder() {
        return new BitbucketCloudWebhookProjectLinksSelfBuilder();
    }

    public static BitbucketCloudWebhookProjectLinksSelfBuilder builder(final BitbucketCloudWebhookProjectLinksSelf from) {
        return new BitbucketCloudWebhookProjectLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookProjectLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookProjectLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookProjectLinksSelf build() {
        return new BitbucketCloudWebhookProjectLinksSelf(href, name);
    }
}
