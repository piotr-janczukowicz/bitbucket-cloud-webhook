package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookCommitSummaryBuilder {

    private String raw;
    private BitbucketCloudWebhookCommitSummaryMarkup markup;
    private String html;

    private BitbucketCloudWebhookCommitSummaryBuilder() {}

    public static BitbucketCloudWebhookCommitSummaryBuilder builder() {
        return new BitbucketCloudWebhookCommitSummaryBuilder();
    }

    public static BitbucketCloudWebhookCommitSummaryBuilder builder(final BitbucketCloudWebhookCommitSummary from) {
        return new BitbucketCloudWebhookCommitSummaryBuilder()
                .raw(from.raw())
                .markup(from.markup())
                .html(from.html());
    }

    public BitbucketCloudWebhookCommitSummaryBuilder raw(final String raw) {
        this.raw = raw;
        return this;
    }

    public BitbucketCloudWebhookCommitSummaryBuilder markup(final BitbucketCloudWebhookCommitSummaryMarkup markup) {
        this.markup = markup;
        return this;
    }

    public BitbucketCloudWebhookCommitSummaryBuilder html(final String html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookCommitSummary build() {
        return new BitbucketCloudWebhookCommitSummary(raw, markup, html);
    }
}
