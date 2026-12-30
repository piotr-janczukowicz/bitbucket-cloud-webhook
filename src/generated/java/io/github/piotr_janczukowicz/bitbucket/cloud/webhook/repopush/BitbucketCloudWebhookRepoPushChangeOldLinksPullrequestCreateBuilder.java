package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeOldLinksPullrequestCreateBuilder {

    private String href;

    private BitbucketCloudWebhookRepoPushChangeOldLinksPullrequestCreateBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeOldLinksPullrequestCreateBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeOldLinksPullrequestCreateBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeOldLinksPullrequestCreateBuilder builder(final BitbucketCloudWebhookRepoPushChangeOldLinksPullrequestCreate from) {
        return new BitbucketCloudWebhookRepoPushChangeOldLinksPullrequestCreateBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoPushChangeOldLinksPullrequestCreateBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldLinksPullrequestCreate build() {
        return new BitbucketCloudWebhookRepoPushChangeOldLinksPullrequestCreate(href);
    }
}
