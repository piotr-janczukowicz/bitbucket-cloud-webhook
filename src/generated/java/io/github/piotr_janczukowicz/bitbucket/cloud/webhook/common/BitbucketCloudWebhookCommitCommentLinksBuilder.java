package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookCommitCommentLinksBuilder {

    private BitbucketCloudWebhookCommitCommentLinksSelf self;
    private BitbucketCloudWebhookCommitCommentLinksHtml html;
    private BitbucketCloudWebhookCommitCommentLinksCode code;

    private BitbucketCloudWebhookCommitCommentLinksBuilder() {}

    public static BitbucketCloudWebhookCommitCommentLinksBuilder builder() {
        return new BitbucketCloudWebhookCommitCommentLinksBuilder();
    }

    public static BitbucketCloudWebhookCommitCommentLinksBuilder builder(final BitbucketCloudWebhookCommitCommentLinks from) {
        return new BitbucketCloudWebhookCommitCommentLinksBuilder()
                .self(from.self())
                .html(from.html())
                .code(from.code());
    }

    public BitbucketCloudWebhookCommitCommentLinksBuilder self(final BitbucketCloudWebhookCommitCommentLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketCloudWebhookCommitCommentLinksBuilder html(final BitbucketCloudWebhookCommitCommentLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookCommitCommentLinksBuilder code(final BitbucketCloudWebhookCommitCommentLinksCode code) {
        this.code = code;
        return this;
    }

    public BitbucketCloudWebhookCommitCommentLinks build() {
        return new BitbucketCloudWebhookCommitCommentLinks(self, html, code);
    }
}
