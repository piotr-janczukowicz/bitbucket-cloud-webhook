package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestSummaryBuilder {

    private String raw;
    private BitbucketCloudWebhookPullrequestSummaryMarkup markup;
    private String html;
    private String type;

    private BitbucketCloudWebhookPullrequestSummaryBuilder() {}

    public static BitbucketCloudWebhookPullrequestSummaryBuilder builder() {
        return new BitbucketCloudWebhookPullrequestSummaryBuilder();
    }

    public static BitbucketCloudWebhookPullrequestSummaryBuilder builder(final BitbucketCloudWebhookPullrequestSummary from) {
        return new BitbucketCloudWebhookPullrequestSummaryBuilder()
                .raw(from.raw())
                .markup(from.markup())
                .html(from.html())
                .type(from.type());
    }

    public BitbucketCloudWebhookPullrequestSummaryBuilder raw(final String raw) {
        this.raw = raw;
        return this;
    }

    public BitbucketCloudWebhookPullrequestSummaryBuilder markup(final BitbucketCloudWebhookPullrequestSummaryMarkup markup) {
        this.markup = markup;
        return this;
    }

    public BitbucketCloudWebhookPullrequestSummaryBuilder html(final String html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookPullrequestSummaryBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookPullrequestSummary build() {
        return new BitbucketCloudWebhookPullrequestSummary(raw, markup, html, type);
    }
}
