package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeNewTargetLinksSelfBuilder {

    private String href;

    private BitbucketCloudWebhookRepoPushChangeNewTargetLinksSelfBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeNewTargetLinksSelfBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeNewTargetLinksSelfBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeNewTargetLinksSelfBuilder builder(final BitbucketCloudWebhookRepoPushChangeNewTargetLinksSelf from) {
        return new BitbucketCloudWebhookRepoPushChangeNewTargetLinksSelfBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoPushChangeNewTargetLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewTargetLinksSelf build() {
        return new BitbucketCloudWebhookRepoPushChangeNewTargetLinksSelf(href);
    }
}
