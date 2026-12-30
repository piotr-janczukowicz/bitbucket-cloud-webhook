package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeOldTargetLinksHtmlBuilder {

    private String href;

    private BitbucketCloudWebhookRepoPushChangeOldTargetLinksHtmlBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeOldTargetLinksHtmlBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeOldTargetLinksHtmlBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeOldTargetLinksHtmlBuilder builder(final BitbucketCloudWebhookRepoPushChangeOldTargetLinksHtml from) {
        return new BitbucketCloudWebhookRepoPushChangeOldTargetLinksHtmlBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoPushChangeOldTargetLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldTargetLinksHtml build() {
        return new BitbucketCloudWebhookRepoPushChangeOldTargetLinksHtml(href);
    }
}
