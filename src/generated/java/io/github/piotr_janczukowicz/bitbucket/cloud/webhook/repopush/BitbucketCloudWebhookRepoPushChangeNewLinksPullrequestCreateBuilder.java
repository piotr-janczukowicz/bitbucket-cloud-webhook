package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeNewLinksPullrequestCreateBuilder {

    private String href;

    private BitbucketCloudWebhookRepoPushChangeNewLinksPullrequestCreateBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeNewLinksPullrequestCreateBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeNewLinksPullrequestCreateBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeNewLinksPullrequestCreateBuilder builder(final BitbucketCloudWebhookRepoPushChangeNewLinksPullrequestCreate from) {
        return new BitbucketCloudWebhookRepoPushChangeNewLinksPullrequestCreateBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoPushChangeNewLinksPullrequestCreateBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewLinksPullrequestCreate build() {
        return new BitbucketCloudWebhookRepoPushChangeNewLinksPullrequestCreate(href);
    }
}
