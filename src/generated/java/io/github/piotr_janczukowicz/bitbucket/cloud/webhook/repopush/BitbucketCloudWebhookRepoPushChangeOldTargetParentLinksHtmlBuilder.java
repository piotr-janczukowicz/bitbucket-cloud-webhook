package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksHtmlBuilder {

    private String href;

    private BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksHtmlBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksHtmlBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksHtmlBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksHtmlBuilder builder(final BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksHtml from) {
        return new BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksHtmlBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksHtml build() {
        return new BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksHtml(href);
    }
}
