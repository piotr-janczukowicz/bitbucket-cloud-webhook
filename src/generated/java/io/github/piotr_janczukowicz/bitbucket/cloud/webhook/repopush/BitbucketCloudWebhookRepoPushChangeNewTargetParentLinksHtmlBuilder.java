package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksHtmlBuilder {

    private String href;

    private BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksHtmlBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksHtmlBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksHtmlBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksHtmlBuilder builder(final BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksHtml from) {
        return new BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksHtmlBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksHtml build() {
        return new BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksHtml(href);
    }
}
