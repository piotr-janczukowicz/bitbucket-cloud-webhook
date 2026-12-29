package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookIssueCommentContentBuilder {

    private String raw;
    private BitbucketCloudWebhookIssueCommentContentMarkup markup;
    private String html;
    private String type;

    private BitbucketCloudWebhookIssueCommentContentBuilder() {}

    public static BitbucketCloudWebhookIssueCommentContentBuilder builder() {
        return new BitbucketCloudWebhookIssueCommentContentBuilder();
    }

    public static BitbucketCloudWebhookIssueCommentContentBuilder builder(final BitbucketCloudWebhookIssueCommentContent from) {
        return new BitbucketCloudWebhookIssueCommentContentBuilder()
                .raw(from.raw())
                .markup(from.markup())
                .html(from.html())
                .type(from.type());
    }

    public BitbucketCloudWebhookIssueCommentContentBuilder raw(final String raw) {
        this.raw = raw;
        return this;
    }

    public BitbucketCloudWebhookIssueCommentContentBuilder markup(final BitbucketCloudWebhookIssueCommentContentMarkup markup) {
        this.markup = markup;
        return this;
    }

    public BitbucketCloudWebhookIssueCommentContentBuilder html(final String html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookIssueCommentContentBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookIssueCommentContent build() {
        return new BitbucketCloudWebhookIssueCommentContent(raw, markup, html, type);
    }
}
