package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookCommitCommentLinksCodeBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookCommitCommentLinksCodeBuilder() {}

    public static BitbucketCloudWebhookCommitCommentLinksCodeBuilder builder() {
        return new BitbucketCloudWebhookCommitCommentLinksCodeBuilder();
    }

    public static BitbucketCloudWebhookCommitCommentLinksCodeBuilder builder(final BitbucketCloudWebhookCommitCommentLinksCode from) {
        return new BitbucketCloudWebhookCommitCommentLinksCodeBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookCommitCommentLinksCodeBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookCommitCommentLinksCodeBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookCommitCommentLinksCode build() {
        return new BitbucketCloudWebhookCommitCommentLinksCode(href, name);
    }
}
