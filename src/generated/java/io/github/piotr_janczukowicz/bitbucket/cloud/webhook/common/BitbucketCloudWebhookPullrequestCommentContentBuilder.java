package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestCommentContentBuilder {

    private String raw;
    private BitbucketCloudWebhookPullrequestCommentContentMarkup markup;
    private String html;
    private String type;

    private BitbucketCloudWebhookPullrequestCommentContentBuilder() {}

    public static BitbucketCloudWebhookPullrequestCommentContentBuilder builder() {
        return new BitbucketCloudWebhookPullrequestCommentContentBuilder();
    }

    public static BitbucketCloudWebhookPullrequestCommentContentBuilder builder(final BitbucketCloudWebhookPullrequestCommentContent from) {
        return new BitbucketCloudWebhookPullrequestCommentContentBuilder()
                .raw(from.raw())
                .markup(from.markup())
                .html(from.html())
                .type(from.type());
    }

    public BitbucketCloudWebhookPullrequestCommentContentBuilder raw(final String raw) {
        this.raw = raw;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentContentBuilder markup(final BitbucketCloudWebhookPullrequestCommentContentMarkup markup) {
        this.markup = markup;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentContentBuilder html(final String html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentContentBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentContent build() {
        return new BitbucketCloudWebhookPullrequestCommentContent(raw, markup, html, type);
    }
}
