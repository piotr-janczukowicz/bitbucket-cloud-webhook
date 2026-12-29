package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeNewTargetLinksHtmlBuilder {

    private String href;

    private BitbucketCloudWebhookRepoPushChangeNewTargetLinksHtmlBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeNewTargetLinksHtmlBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeNewTargetLinksHtmlBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeNewTargetLinksHtmlBuilder builder(final BitbucketCloudWebhookRepoPushChangeNewTargetLinksHtml from) {
        return new BitbucketCloudWebhookRepoPushChangeNewTargetLinksHtmlBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoPushChangeNewTargetLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewTargetLinksHtml build() {
        return new BitbucketCloudWebhookRepoPushChangeNewTargetLinksHtml(href);
    }
}
