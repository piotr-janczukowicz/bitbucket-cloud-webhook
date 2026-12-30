package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repotransfer;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookWorkspaceLinksSnippetsBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookWorkspaceLinksSnippetsBuilder() {}

    public static BitbucketCloudWebhookWorkspaceLinksSnippetsBuilder builder() {
        return new BitbucketCloudWebhookWorkspaceLinksSnippetsBuilder();
    }

    public static BitbucketCloudWebhookWorkspaceLinksSnippetsBuilder builder(final BitbucketCloudWebhookWorkspaceLinksSnippets from) {
        return new BitbucketCloudWebhookWorkspaceLinksSnippetsBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookWorkspaceLinksSnippetsBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceLinksSnippetsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceLinksSnippets build() {
        return new BitbucketCloudWebhookWorkspaceLinksSnippets(href, name);
    }
}
