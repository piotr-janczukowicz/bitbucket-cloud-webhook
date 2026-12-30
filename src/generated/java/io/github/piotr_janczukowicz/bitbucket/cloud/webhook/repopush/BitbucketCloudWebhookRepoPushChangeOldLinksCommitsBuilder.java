package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeOldLinksCommitsBuilder {

    private String href;

    private BitbucketCloudWebhookRepoPushChangeOldLinksCommitsBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeOldLinksCommitsBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeOldLinksCommitsBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeOldLinksCommitsBuilder builder(final BitbucketCloudWebhookRepoPushChangeOldLinksCommits from) {
        return new BitbucketCloudWebhookRepoPushChangeOldLinksCommitsBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoPushChangeOldLinksCommitsBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldLinksCommits build() {
        return new BitbucketCloudWebhookRepoPushChangeOldLinksCommits(href);
    }
}
