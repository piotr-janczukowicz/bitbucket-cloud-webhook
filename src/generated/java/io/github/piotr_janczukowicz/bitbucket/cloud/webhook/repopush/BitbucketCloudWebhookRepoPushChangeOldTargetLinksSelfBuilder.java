package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeOldTargetLinksSelfBuilder {

    private String href;

    private BitbucketCloudWebhookRepoPushChangeOldTargetLinksSelfBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeOldTargetLinksSelfBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeOldTargetLinksSelfBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeOldTargetLinksSelfBuilder builder(final BitbucketCloudWebhookRepoPushChangeOldTargetLinksSelf from) {
        return new BitbucketCloudWebhookRepoPushChangeOldTargetLinksSelfBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoPushChangeOldTargetLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldTargetLinksSelf build() {
        return new BitbucketCloudWebhookRepoPushChangeOldTargetLinksSelf(href);
    }
}
