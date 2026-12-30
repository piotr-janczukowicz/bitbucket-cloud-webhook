package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeOldTargetLinksBuilder {

    private BitbucketCloudWebhookRepoPushChangeOldTargetLinksSelf self;
    private BitbucketCloudWebhookRepoPushChangeOldTargetLinksHtml html;

    private BitbucketCloudWebhookRepoPushChangeOldTargetLinksBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeOldTargetLinksBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeOldTargetLinksBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeOldTargetLinksBuilder builder(final BitbucketCloudWebhookRepoPushChangeOldTargetLinks from) {
        return new BitbucketCloudWebhookRepoPushChangeOldTargetLinksBuilder()
                .self(from.self())
                .html(from.html());
    }

    public BitbucketCloudWebhookRepoPushChangeOldTargetLinksBuilder self(final BitbucketCloudWebhookRepoPushChangeOldTargetLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldTargetLinksBuilder html(final BitbucketCloudWebhookRepoPushChangeOldTargetLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldTargetLinks build() {
        return new BitbucketCloudWebhookRepoPushChangeOldTargetLinks(self, html);
    }
}
