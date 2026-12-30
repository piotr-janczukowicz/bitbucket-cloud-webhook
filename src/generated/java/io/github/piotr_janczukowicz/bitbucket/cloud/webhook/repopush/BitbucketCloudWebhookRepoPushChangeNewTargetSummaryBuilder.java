package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeNewTargetSummaryBuilder {

    private String type;
    private String raw;
    private String markup;
    private String html;

    private BitbucketCloudWebhookRepoPushChangeNewTargetSummaryBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeNewTargetSummaryBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeNewTargetSummaryBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeNewTargetSummaryBuilder builder(final BitbucketCloudWebhookRepoPushChangeNewTargetSummary from) {
        return new BitbucketCloudWebhookRepoPushChangeNewTargetSummaryBuilder()
                .type(from.type())
                .raw(from.raw())
                .markup(from.markup())
                .html(from.html());
    }

    public BitbucketCloudWebhookRepoPushChangeNewTargetSummaryBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewTargetSummaryBuilder raw(final String raw) {
        this.raw = raw;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewTargetSummaryBuilder markup(final String markup) {
        this.markup = markup;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewTargetSummaryBuilder html(final String html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewTargetSummary build() {
        return new BitbucketCloudWebhookRepoPushChangeNewTargetSummary(type, raw, markup, html);
    }
}
