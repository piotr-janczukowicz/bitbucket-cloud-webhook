package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookBranchLinksHtmlBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookBranchLinksHtmlBuilder() {}

    public static BitbucketCloudWebhookBranchLinksHtmlBuilder builder() {
        return new BitbucketCloudWebhookBranchLinksHtmlBuilder();
    }

    public static BitbucketCloudWebhookBranchLinksHtmlBuilder builder(final BitbucketCloudWebhookBranchLinksHtml from) {
        return new BitbucketCloudWebhookBranchLinksHtmlBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookBranchLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookBranchLinksHtmlBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookBranchLinksHtml build() {
        return new BitbucketCloudWebhookBranchLinksHtml(href, name);
    }
}
