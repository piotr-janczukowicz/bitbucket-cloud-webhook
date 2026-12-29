package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookProjectLinksHtmlBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookProjectLinksHtmlBuilder() {}

    public static BitbucketCloudWebhookProjectLinksHtmlBuilder builder() {
        return new BitbucketCloudWebhookProjectLinksHtmlBuilder();
    }

    public static BitbucketCloudWebhookProjectLinksHtmlBuilder builder(final BitbucketCloudWebhookProjectLinksHtml from) {
        return new BitbucketCloudWebhookProjectLinksHtmlBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookProjectLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookProjectLinksHtmlBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookProjectLinksHtml build() {
        return new BitbucketCloudWebhookProjectLinksHtml(href, name);
    }
}
