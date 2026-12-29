package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeNewTargetLinksBuilder {

    private BitbucketCloudWebhookRepoPushChangeNewTargetLinksSelf self;
    private BitbucketCloudWebhookRepoPushChangeNewTargetLinksHtml html;

    private BitbucketCloudWebhookRepoPushChangeNewTargetLinksBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeNewTargetLinksBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeNewTargetLinksBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeNewTargetLinksBuilder builder(final BitbucketCloudWebhookRepoPushChangeNewTargetLinks from) {
        return new BitbucketCloudWebhookRepoPushChangeNewTargetLinksBuilder()
                .self(from.self())
                .html(from.html());
    }

    public BitbucketCloudWebhookRepoPushChangeNewTargetLinksBuilder self(final BitbucketCloudWebhookRepoPushChangeNewTargetLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewTargetLinksBuilder html(final BitbucketCloudWebhookRepoPushChangeNewTargetLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewTargetLinks build() {
        return new BitbucketCloudWebhookRepoPushChangeNewTargetLinks(self, html);
    }
}
