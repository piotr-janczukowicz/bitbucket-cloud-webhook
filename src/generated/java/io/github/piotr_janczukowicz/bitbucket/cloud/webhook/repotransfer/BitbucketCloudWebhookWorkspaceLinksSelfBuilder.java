package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repotransfer;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookWorkspaceLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookWorkspaceLinksSelfBuilder() {}

    public static BitbucketCloudWebhookWorkspaceLinksSelfBuilder builder() {
        return new BitbucketCloudWebhookWorkspaceLinksSelfBuilder();
    }

    public static BitbucketCloudWebhookWorkspaceLinksSelfBuilder builder(final BitbucketCloudWebhookWorkspaceLinksSelf from) {
        return new BitbucketCloudWebhookWorkspaceLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookWorkspaceLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceLinksSelf build() {
        return new BitbucketCloudWebhookWorkspaceLinksSelf(href, name);
    }
}
