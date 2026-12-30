package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookCommitstatusLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookCommitstatusLinksSelfBuilder() {}

    public static BitbucketCloudWebhookCommitstatusLinksSelfBuilder builder() {
        return new BitbucketCloudWebhookCommitstatusLinksSelfBuilder();
    }

    public static BitbucketCloudWebhookCommitstatusLinksSelfBuilder builder(final BitbucketCloudWebhookCommitstatusLinksSelf from) {
        return new BitbucketCloudWebhookCommitstatusLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookCommitstatusLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookCommitstatusLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookCommitstatusLinksSelf build() {
        return new BitbucketCloudWebhookCommitstatusLinksSelf(href, name);
    }
}
