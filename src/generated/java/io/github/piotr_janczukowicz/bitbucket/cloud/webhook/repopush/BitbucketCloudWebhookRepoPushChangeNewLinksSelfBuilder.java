package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeNewLinksSelfBuilder {

    private String href;

    private BitbucketCloudWebhookRepoPushChangeNewLinksSelfBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeNewLinksSelfBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeNewLinksSelfBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeNewLinksSelfBuilder builder(final BitbucketCloudWebhookRepoPushChangeNewLinksSelf from) {
        return new BitbucketCloudWebhookRepoPushChangeNewLinksSelfBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoPushChangeNewLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewLinksSelf build() {
        return new BitbucketCloudWebhookRepoPushChangeNewLinksSelf(href);
    }
}
