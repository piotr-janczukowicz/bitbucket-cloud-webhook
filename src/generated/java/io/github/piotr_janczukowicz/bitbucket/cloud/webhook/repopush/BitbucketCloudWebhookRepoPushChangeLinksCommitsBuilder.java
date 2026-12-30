package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeLinksCommitsBuilder {

    private String href;

    private BitbucketCloudWebhookRepoPushChangeLinksCommitsBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeLinksCommitsBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeLinksCommitsBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeLinksCommitsBuilder builder(final BitbucketCloudWebhookRepoPushChangeLinksCommits from) {
        return new BitbucketCloudWebhookRepoPushChangeLinksCommitsBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoPushChangeLinksCommitsBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeLinksCommits build() {
        return new BitbucketCloudWebhookRepoPushChangeLinksCommits(href);
    }
}
