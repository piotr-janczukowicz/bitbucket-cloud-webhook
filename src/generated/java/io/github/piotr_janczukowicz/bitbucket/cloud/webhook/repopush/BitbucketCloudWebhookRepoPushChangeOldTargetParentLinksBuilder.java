package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksBuilder {

    private BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksSelf self;
    private BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksHtml html;

    private BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksBuilder builder(final BitbucketCloudWebhookRepoPushChangeOldTargetParentLinks from) {
        return new BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksBuilder()
                .self(from.self())
                .html(from.html());
    }

    public BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksBuilder self(final BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksBuilder html(final BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldTargetParentLinks build() {
        return new BitbucketCloudWebhookRepoPushChangeOldTargetParentLinks(self, html);
    }
}
