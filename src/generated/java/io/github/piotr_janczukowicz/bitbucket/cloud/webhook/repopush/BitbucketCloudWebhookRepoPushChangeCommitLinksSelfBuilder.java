package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeCommitLinksSelfBuilder {

    private String href;

    private BitbucketCloudWebhookRepoPushChangeCommitLinksSelfBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeCommitLinksSelfBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeCommitLinksSelfBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeCommitLinksSelfBuilder builder(final BitbucketCloudWebhookRepoPushChangeCommitLinksSelf from) {
        return new BitbucketCloudWebhookRepoPushChangeCommitLinksSelfBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoPushChangeCommitLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeCommitLinksSelf build() {
        return new BitbucketCloudWebhookRepoPushChangeCommitLinksSelf(href);
    }
}
