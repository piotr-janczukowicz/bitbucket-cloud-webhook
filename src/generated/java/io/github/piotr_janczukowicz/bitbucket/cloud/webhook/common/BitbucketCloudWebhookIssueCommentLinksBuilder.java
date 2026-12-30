package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookIssueCommentLinksBuilder {

    private BitbucketCloudWebhookIssueCommentLinksSelf self;
    private BitbucketCloudWebhookIssueCommentLinksHtml html;
    private BitbucketCloudWebhookIssueCommentLinksCode code;

    private BitbucketCloudWebhookIssueCommentLinksBuilder() {}

    public static BitbucketCloudWebhookIssueCommentLinksBuilder builder() {
        return new BitbucketCloudWebhookIssueCommentLinksBuilder();
    }

    public static BitbucketCloudWebhookIssueCommentLinksBuilder builder(final BitbucketCloudWebhookIssueCommentLinks from) {
        return new BitbucketCloudWebhookIssueCommentLinksBuilder()
                .self(from.self())
                .html(from.html())
                .code(from.code());
    }

    public BitbucketCloudWebhookIssueCommentLinksBuilder self(final BitbucketCloudWebhookIssueCommentLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketCloudWebhookIssueCommentLinksBuilder html(final BitbucketCloudWebhookIssueCommentLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookIssueCommentLinksBuilder code(final BitbucketCloudWebhookIssueCommentLinksCode code) {
        this.code = code;
        return this;
    }

    public BitbucketCloudWebhookIssueCommentLinks build() {
        return new BitbucketCloudWebhookIssueCommentLinks(self, html, code);
    }
}
