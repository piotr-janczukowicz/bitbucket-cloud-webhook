package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeOldLinksSelfBuilder {

    private String href;

    private BitbucketCloudWebhookRepoPushChangeOldLinksSelfBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeOldLinksSelfBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeOldLinksSelfBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeOldLinksSelfBuilder builder(final BitbucketCloudWebhookRepoPushChangeOldLinksSelf from) {
        return new BitbucketCloudWebhookRepoPushChangeOldLinksSelfBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoPushChangeOldLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldLinksSelf build() {
        return new BitbucketCloudWebhookRepoPushChangeOldLinksSelf(href);
    }
}
