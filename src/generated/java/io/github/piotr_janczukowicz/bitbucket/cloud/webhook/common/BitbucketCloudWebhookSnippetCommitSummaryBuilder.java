package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookSnippetCommitSummaryBuilder {

    private String raw;
    private BitbucketCloudWebhookSnippetCommitSummaryMarkup markup;
    private String html;

    private BitbucketCloudWebhookSnippetCommitSummaryBuilder() {}

    public static BitbucketCloudWebhookSnippetCommitSummaryBuilder builder() {
        return new BitbucketCloudWebhookSnippetCommitSummaryBuilder();
    }

    public static BitbucketCloudWebhookSnippetCommitSummaryBuilder builder(final BitbucketCloudWebhookSnippetCommitSummary from) {
        return new BitbucketCloudWebhookSnippetCommitSummaryBuilder()
                .raw(from.raw())
                .markup(from.markup())
                .html(from.html());
    }

    public BitbucketCloudWebhookSnippetCommitSummaryBuilder raw(final String raw) {
        this.raw = raw;
        return this;
    }

    public BitbucketCloudWebhookSnippetCommitSummaryBuilder markup(final BitbucketCloudWebhookSnippetCommitSummaryMarkup markup) {
        this.markup = markup;
        return this;
    }

    public BitbucketCloudWebhookSnippetCommitSummaryBuilder html(final String html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookSnippetCommitSummary build() {
        return new BitbucketCloudWebhookSnippetCommitSummary(raw, markup, html);
    }
}
