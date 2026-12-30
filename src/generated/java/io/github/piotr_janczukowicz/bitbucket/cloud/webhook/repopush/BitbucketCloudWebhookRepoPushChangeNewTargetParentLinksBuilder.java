package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksBuilder {

    private BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksSelf self;
    private BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksHtml html;

    private BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksBuilder builder(final BitbucketCloudWebhookRepoPushChangeNewTargetParentLinks from) {
        return new BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksBuilder()
                .self(from.self())
                .html(from.html());
    }

    public BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksBuilder self(final BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksBuilder html(final BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewTargetParentLinks build() {
        return new BitbucketCloudWebhookRepoPushChangeNewTargetParentLinks(self, html);
    }
}
