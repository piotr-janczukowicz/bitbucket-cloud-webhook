package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestCommentLinksBuilder {

    private BitbucketCloudWebhookPullrequestCommentLinksSelf self;
    private BitbucketCloudWebhookPullrequestCommentLinksHtml html;
    private BitbucketCloudWebhookPullrequestCommentLinksCode code;

    private BitbucketCloudWebhookPullrequestCommentLinksBuilder() {}

    public static BitbucketCloudWebhookPullrequestCommentLinksBuilder builder() {
        return new BitbucketCloudWebhookPullrequestCommentLinksBuilder();
    }

    public static BitbucketCloudWebhookPullrequestCommentLinksBuilder builder(final BitbucketCloudWebhookPullrequestCommentLinks from) {
        return new BitbucketCloudWebhookPullrequestCommentLinksBuilder()
                .self(from.self())
                .html(from.html())
                .code(from.code());
    }

    public BitbucketCloudWebhookPullrequestCommentLinksBuilder self(final BitbucketCloudWebhookPullrequestCommentLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentLinksBuilder html(final BitbucketCloudWebhookPullrequestCommentLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentLinksBuilder code(final BitbucketCloudWebhookPullrequestCommentLinksCode code) {
        this.code = code;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentLinks build() {
        return new BitbucketCloudWebhookPullrequestCommentLinks(self, html, code);
    }
}
