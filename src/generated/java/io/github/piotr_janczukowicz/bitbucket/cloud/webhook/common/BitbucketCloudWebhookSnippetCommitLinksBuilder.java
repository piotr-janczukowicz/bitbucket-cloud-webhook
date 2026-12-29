package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookSnippetCommitLinksBuilder {

    private BitbucketCloudWebhookSnippetCommitLinksSelf self;
    private BitbucketCloudWebhookSnippetCommitLinksHtml html;
    private BitbucketCloudWebhookSnippetCommitLinksDiff diff;

    private BitbucketCloudWebhookSnippetCommitLinksBuilder() {}

    public static BitbucketCloudWebhookSnippetCommitLinksBuilder builder() {
        return new BitbucketCloudWebhookSnippetCommitLinksBuilder();
    }

    public static BitbucketCloudWebhookSnippetCommitLinksBuilder builder(final BitbucketCloudWebhookSnippetCommitLinks from) {
        return new BitbucketCloudWebhookSnippetCommitLinksBuilder()
                .self(from.self())
                .html(from.html())
                .diff(from.diff());
    }

    public BitbucketCloudWebhookSnippetCommitLinksBuilder self(final BitbucketCloudWebhookSnippetCommitLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketCloudWebhookSnippetCommitLinksBuilder html(final BitbucketCloudWebhookSnippetCommitLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookSnippetCommitLinksBuilder diff(final BitbucketCloudWebhookSnippetCommitLinksDiff diff) {
        this.diff = diff;
        return this;
    }

    public BitbucketCloudWebhookSnippetCommitLinks build() {
        return new BitbucketCloudWebhookSnippetCommitLinks(self, html, diff);
    }
}
