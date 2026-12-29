package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeOldLinksHtmlBuilder {

    private String href;

    private BitbucketCloudWebhookRepoPushChangeOldLinksHtmlBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeOldLinksHtmlBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeOldLinksHtmlBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeOldLinksHtmlBuilder builder(final BitbucketCloudWebhookRepoPushChangeOldLinksHtml from) {
        return new BitbucketCloudWebhookRepoPushChangeOldLinksHtmlBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoPushChangeOldLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldLinksHtml build() {
        return new BitbucketCloudWebhookRepoPushChangeOldLinksHtml(href);
    }
}
