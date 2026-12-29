package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repotransfer;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookWorkspaceLinksHtmlBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookWorkspaceLinksHtmlBuilder() {}

    public static BitbucketCloudWebhookWorkspaceLinksHtmlBuilder builder() {
        return new BitbucketCloudWebhookWorkspaceLinksHtmlBuilder();
    }

    public static BitbucketCloudWebhookWorkspaceLinksHtmlBuilder builder(final BitbucketCloudWebhookWorkspaceLinksHtml from) {
        return new BitbucketCloudWebhookWorkspaceLinksHtmlBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookWorkspaceLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceLinksHtmlBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceLinksHtml build() {
        return new BitbucketCloudWebhookWorkspaceLinksHtml(href, name);
    }
}
