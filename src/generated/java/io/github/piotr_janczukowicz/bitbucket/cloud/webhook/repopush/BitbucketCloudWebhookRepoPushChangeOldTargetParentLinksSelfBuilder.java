package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksSelfBuilder {

    private String href;

    private BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksSelfBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksSelfBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksSelfBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksSelfBuilder builder(final BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksSelf from) {
        return new BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksSelfBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksSelf build() {
        return new BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksSelf(href);
    }
}
