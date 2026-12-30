package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookSnippetCommitLinksHtmlBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookSnippetCommitLinksHtmlBuilder() {}

    public static BitbucketCloudWebhookSnippetCommitLinksHtmlBuilder builder() {
        return new BitbucketCloudWebhookSnippetCommitLinksHtmlBuilder();
    }

    public static BitbucketCloudWebhookSnippetCommitLinksHtmlBuilder builder(final BitbucketCloudWebhookSnippetCommitLinksHtml from) {
        return new BitbucketCloudWebhookSnippetCommitLinksHtmlBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookSnippetCommitLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookSnippetCommitLinksHtmlBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookSnippetCommitLinksHtml build() {
        return new BitbucketCloudWebhookSnippetCommitLinksHtml(href, name);
    }
}
