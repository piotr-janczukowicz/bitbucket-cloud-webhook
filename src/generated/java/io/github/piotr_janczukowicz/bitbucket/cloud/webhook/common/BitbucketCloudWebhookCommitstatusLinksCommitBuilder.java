package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookCommitstatusLinksCommitBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookCommitstatusLinksCommitBuilder() {}

    public static BitbucketCloudWebhookCommitstatusLinksCommitBuilder builder() {
        return new BitbucketCloudWebhookCommitstatusLinksCommitBuilder();
    }

    public static BitbucketCloudWebhookCommitstatusLinksCommitBuilder builder(final BitbucketCloudWebhookCommitstatusLinksCommit from) {
        return new BitbucketCloudWebhookCommitstatusLinksCommitBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookCommitstatusLinksCommitBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookCommitstatusLinksCommitBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookCommitstatusLinksCommit build() {
        return new BitbucketCloudWebhookCommitstatusLinksCommit(href, name);
    }
}
