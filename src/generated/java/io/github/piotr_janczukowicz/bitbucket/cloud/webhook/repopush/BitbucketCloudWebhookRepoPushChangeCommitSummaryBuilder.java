package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeCommitSummaryBuilder {

    private String type;
    private String raw;
    private String markup;
    private String html;

    private BitbucketCloudWebhookRepoPushChangeCommitSummaryBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeCommitSummaryBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeCommitSummaryBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeCommitSummaryBuilder builder(final BitbucketCloudWebhookRepoPushChangeCommitSummary from) {
        return new BitbucketCloudWebhookRepoPushChangeCommitSummaryBuilder()
                .type(from.type())
                .raw(from.raw())
                .markup(from.markup())
                .html(from.html());
    }

    public BitbucketCloudWebhookRepoPushChangeCommitSummaryBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeCommitSummaryBuilder raw(final String raw) {
        this.raw = raw;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeCommitSummaryBuilder markup(final String markup) {
        this.markup = markup;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeCommitSummaryBuilder html(final String html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeCommitSummary build() {
        return new BitbucketCloudWebhookRepoPushChangeCommitSummary(type, raw, markup, html);
    }
}
