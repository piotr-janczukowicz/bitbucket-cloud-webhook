package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksSelfBuilder {

    private String href;

    private BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksSelfBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksSelfBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksSelfBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksSelfBuilder builder(final BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksSelf from) {
        return new BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksSelfBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksSelf build() {
        return new BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksSelf(href);
    }
}
