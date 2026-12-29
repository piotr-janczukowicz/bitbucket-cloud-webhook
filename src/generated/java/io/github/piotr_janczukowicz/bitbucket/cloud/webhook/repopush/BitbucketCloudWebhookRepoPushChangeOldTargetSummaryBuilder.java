package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeOldTargetSummaryBuilder {

    private String type;
    private String raw;
    private String markup;
    private String html;

    private BitbucketCloudWebhookRepoPushChangeOldTargetSummaryBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeOldTargetSummaryBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeOldTargetSummaryBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeOldTargetSummaryBuilder builder(final BitbucketCloudWebhookRepoPushChangeOldTargetSummary from) {
        return new BitbucketCloudWebhookRepoPushChangeOldTargetSummaryBuilder()
                .type(from.type())
                .raw(from.raw())
                .markup(from.markup())
                .html(from.html());
    }

    public BitbucketCloudWebhookRepoPushChangeOldTargetSummaryBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldTargetSummaryBuilder raw(final String raw) {
        this.raw = raw;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldTargetSummaryBuilder markup(final String markup) {
        this.markup = markup;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldTargetSummaryBuilder html(final String html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldTargetSummary build() {
        return new BitbucketCloudWebhookRepoPushChangeOldTargetSummary(type, raw, markup, html);
    }
}
