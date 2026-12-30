package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookCommitCommentContentBuilder {

    private String raw;
    private BitbucketCloudWebhookCommitCommentContentMarkup markup;
    private String html;
    private String type;

    private BitbucketCloudWebhookCommitCommentContentBuilder() {}

    public static BitbucketCloudWebhookCommitCommentContentBuilder builder() {
        return new BitbucketCloudWebhookCommitCommentContentBuilder();
    }

    public static BitbucketCloudWebhookCommitCommentContentBuilder builder(final BitbucketCloudWebhookCommitCommentContent from) {
        return new BitbucketCloudWebhookCommitCommentContentBuilder()
                .raw(from.raw())
                .markup(from.markup())
                .html(from.html())
                .type(from.type());
    }

    public BitbucketCloudWebhookCommitCommentContentBuilder raw(final String raw) {
        this.raw = raw;
        return this;
    }

    public BitbucketCloudWebhookCommitCommentContentBuilder markup(final BitbucketCloudWebhookCommitCommentContentMarkup markup) {
        this.markup = markup;
        return this;
    }

    public BitbucketCloudWebhookCommitCommentContentBuilder html(final String html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookCommitCommentContentBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookCommitCommentContent build() {
        return new BitbucketCloudWebhookCommitCommentContent(raw, markup, html, type);
    }
}
