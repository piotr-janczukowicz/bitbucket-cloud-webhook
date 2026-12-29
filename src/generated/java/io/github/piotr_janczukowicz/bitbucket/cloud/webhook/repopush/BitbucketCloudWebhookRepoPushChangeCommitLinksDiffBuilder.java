package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeCommitLinksDiffBuilder {

    private String href;

    private BitbucketCloudWebhookRepoPushChangeCommitLinksDiffBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeCommitLinksDiffBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeCommitLinksDiffBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeCommitLinksDiffBuilder builder(final BitbucketCloudWebhookRepoPushChangeCommitLinksDiff from) {
        return new BitbucketCloudWebhookRepoPushChangeCommitLinksDiffBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoPushChangeCommitLinksDiffBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeCommitLinksDiff build() {
        return new BitbucketCloudWebhookRepoPushChangeCommitLinksDiff(href);
    }
}
