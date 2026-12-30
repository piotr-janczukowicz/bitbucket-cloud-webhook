package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeLinksHtmlBuilder {

    private String href;

    private BitbucketCloudWebhookRepoPushChangeLinksHtmlBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeLinksHtmlBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeLinksHtmlBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeLinksHtmlBuilder builder(final BitbucketCloudWebhookRepoPushChangeLinksHtml from) {
        return new BitbucketCloudWebhookRepoPushChangeLinksHtmlBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoPushChangeLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeLinksHtml build() {
        return new BitbucketCloudWebhookRepoPushChangeLinksHtml(href);
    }
}
