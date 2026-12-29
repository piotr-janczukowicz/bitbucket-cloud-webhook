package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookIssueCommentLinksHtmlBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookIssueCommentLinksHtmlBuilder() {}

    public static BitbucketCloudWebhookIssueCommentLinksHtmlBuilder builder() {
        return new BitbucketCloudWebhookIssueCommentLinksHtmlBuilder();
    }

    public static BitbucketCloudWebhookIssueCommentLinksHtmlBuilder builder(final BitbucketCloudWebhookIssueCommentLinksHtml from) {
        return new BitbucketCloudWebhookIssueCommentLinksHtmlBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookIssueCommentLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookIssueCommentLinksHtmlBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookIssueCommentLinksHtml build() {
        return new BitbucketCloudWebhookIssueCommentLinksHtml(href, name);
    }
}
