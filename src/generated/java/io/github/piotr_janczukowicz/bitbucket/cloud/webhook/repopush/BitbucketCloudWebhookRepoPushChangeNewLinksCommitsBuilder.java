package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeNewLinksCommitsBuilder {

    private String href;

    private BitbucketCloudWebhookRepoPushChangeNewLinksCommitsBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeNewLinksCommitsBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeNewLinksCommitsBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeNewLinksCommitsBuilder builder(final BitbucketCloudWebhookRepoPushChangeNewLinksCommits from) {
        return new BitbucketCloudWebhookRepoPushChangeNewLinksCommitsBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoPushChangeNewLinksCommitsBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewLinksCommits build() {
        return new BitbucketCloudWebhookRepoPushChangeNewLinksCommits(href);
    }
}
