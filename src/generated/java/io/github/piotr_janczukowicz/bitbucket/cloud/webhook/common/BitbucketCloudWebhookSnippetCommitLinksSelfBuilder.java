package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookSnippetCommitLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookSnippetCommitLinksSelfBuilder() {}

    public static BitbucketCloudWebhookSnippetCommitLinksSelfBuilder builder() {
        return new BitbucketCloudWebhookSnippetCommitLinksSelfBuilder();
    }

    public static BitbucketCloudWebhookSnippetCommitLinksSelfBuilder builder(final BitbucketCloudWebhookSnippetCommitLinksSelf from) {
        return new BitbucketCloudWebhookSnippetCommitLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookSnippetCommitLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookSnippetCommitLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookSnippetCommitLinksSelf build() {
        return new BitbucketCloudWebhookSnippetCommitLinksSelf(href, name);
    }
}
