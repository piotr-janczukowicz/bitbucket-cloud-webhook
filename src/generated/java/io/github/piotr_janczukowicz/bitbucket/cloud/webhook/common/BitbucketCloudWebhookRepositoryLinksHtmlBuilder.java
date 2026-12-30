package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepositoryLinksHtmlBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookRepositoryLinksHtmlBuilder() {}

    public static BitbucketCloudWebhookRepositoryLinksHtmlBuilder builder() {
        return new BitbucketCloudWebhookRepositoryLinksHtmlBuilder();
    }

    public static BitbucketCloudWebhookRepositoryLinksHtmlBuilder builder(final BitbucketCloudWebhookRepositoryLinksHtml from) {
        return new BitbucketCloudWebhookRepositoryLinksHtmlBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookRepositoryLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksHtmlBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksHtml build() {
        return new BitbucketCloudWebhookRepositoryLinksHtml(href, name);
    }
}
