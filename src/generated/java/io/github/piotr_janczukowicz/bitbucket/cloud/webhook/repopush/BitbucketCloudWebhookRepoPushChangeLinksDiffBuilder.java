package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeLinksDiffBuilder {

    private String href;

    private BitbucketCloudWebhookRepoPushChangeLinksDiffBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeLinksDiffBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeLinksDiffBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeLinksDiffBuilder builder(final BitbucketCloudWebhookRepoPushChangeLinksDiff from) {
        return new BitbucketCloudWebhookRepoPushChangeLinksDiffBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoPushChangeLinksDiffBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeLinksDiff build() {
        return new BitbucketCloudWebhookRepoPushChangeLinksDiff(href);
    }
}
