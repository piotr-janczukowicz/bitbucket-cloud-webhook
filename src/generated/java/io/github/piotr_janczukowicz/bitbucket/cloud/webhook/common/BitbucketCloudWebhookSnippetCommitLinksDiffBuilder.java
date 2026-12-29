package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookSnippetCommitLinksDiffBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookSnippetCommitLinksDiffBuilder() {}

    public static BitbucketCloudWebhookSnippetCommitLinksDiffBuilder builder() {
        return new BitbucketCloudWebhookSnippetCommitLinksDiffBuilder();
    }

    public static BitbucketCloudWebhookSnippetCommitLinksDiffBuilder builder(final BitbucketCloudWebhookSnippetCommitLinksDiff from) {
        return new BitbucketCloudWebhookSnippetCommitLinksDiffBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookSnippetCommitLinksDiffBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookSnippetCommitLinksDiffBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookSnippetCommitLinksDiff build() {
        return new BitbucketCloudWebhookSnippetCommitLinksDiff(href, name);
    }
}
