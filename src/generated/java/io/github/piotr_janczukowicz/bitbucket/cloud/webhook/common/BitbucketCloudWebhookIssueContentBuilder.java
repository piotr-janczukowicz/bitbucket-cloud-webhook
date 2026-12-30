package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookIssueContentBuilder {

    private String raw;
    private String html;
    private String markup;

    private BitbucketCloudWebhookIssueContentBuilder() {}

    public static BitbucketCloudWebhookIssueContentBuilder builder() {
        return new BitbucketCloudWebhookIssueContentBuilder();
    }

    public static BitbucketCloudWebhookIssueContentBuilder builder(final BitbucketCloudWebhookIssueContent from) {
        return new BitbucketCloudWebhookIssueContentBuilder()
                .raw(from.raw())
                .html(from.html())
                .markup(from.markup());
    }

    public BitbucketCloudWebhookIssueContentBuilder raw(final String raw) {
        this.raw = raw;
        return this;
    }

    public BitbucketCloudWebhookIssueContentBuilder html(final String html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookIssueContentBuilder markup(final String markup) {
        this.markup = markup;
        return this;
    }

    public BitbucketCloudWebhookIssueContent build() {
        return new BitbucketCloudWebhookIssueContent(raw, html, markup);
    }
}
