package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeCommitLinksApproveBuilder {

    private String href;

    private BitbucketCloudWebhookRepoPushChangeCommitLinksApproveBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeCommitLinksApproveBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeCommitLinksApproveBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeCommitLinksApproveBuilder builder(final BitbucketCloudWebhookRepoPushChangeCommitLinksApprove from) {
        return new BitbucketCloudWebhookRepoPushChangeCommitLinksApproveBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoPushChangeCommitLinksApproveBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeCommitLinksApprove build() {
        return new BitbucketCloudWebhookRepoPushChangeCommitLinksApprove(href);
    }
}
