package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookCommitCommentLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookCommitCommentLinksSelfBuilder() {}

    public static BitbucketCloudWebhookCommitCommentLinksSelfBuilder builder() {
        return new BitbucketCloudWebhookCommitCommentLinksSelfBuilder();
    }

    public static BitbucketCloudWebhookCommitCommentLinksSelfBuilder builder(final BitbucketCloudWebhookCommitCommentLinksSelf from) {
        return new BitbucketCloudWebhookCommitCommentLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookCommitCommentLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookCommitCommentLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookCommitCommentLinksSelf build() {
        return new BitbucketCloudWebhookCommitCommentLinksSelf(href, name);
    }
}
