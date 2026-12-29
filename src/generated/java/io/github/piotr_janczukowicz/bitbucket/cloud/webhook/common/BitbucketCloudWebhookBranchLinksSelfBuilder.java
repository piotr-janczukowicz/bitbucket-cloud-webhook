package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookBranchLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookBranchLinksSelfBuilder() {}

    public static BitbucketCloudWebhookBranchLinksSelfBuilder builder() {
        return new BitbucketCloudWebhookBranchLinksSelfBuilder();
    }

    public static BitbucketCloudWebhookBranchLinksSelfBuilder builder(final BitbucketCloudWebhookBranchLinksSelf from) {
        return new BitbucketCloudWebhookBranchLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookBranchLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookBranchLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookBranchLinksSelf build() {
        return new BitbucketCloudWebhookBranchLinksSelf(href, name);
    }
}
