package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeNewLinksHtmlBuilder {

    private String href;

    private BitbucketCloudWebhookRepoPushChangeNewLinksHtmlBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeNewLinksHtmlBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeNewLinksHtmlBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeNewLinksHtmlBuilder builder(final BitbucketCloudWebhookRepoPushChangeNewLinksHtml from) {
        return new BitbucketCloudWebhookRepoPushChangeNewLinksHtmlBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoPushChangeNewLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewLinksHtml build() {
        return new BitbucketCloudWebhookRepoPushChangeNewLinksHtml(href);
    }
}
