package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeCommitLinksCommentsBuilder {

    private String href;

    private BitbucketCloudWebhookRepoPushChangeCommitLinksCommentsBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeCommitLinksCommentsBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeCommitLinksCommentsBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeCommitLinksCommentsBuilder builder(final BitbucketCloudWebhookRepoPushChangeCommitLinksComments from) {
        return new BitbucketCloudWebhookRepoPushChangeCommitLinksCommentsBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoPushChangeCommitLinksCommentsBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeCommitLinksComments build() {
        return new BitbucketCloudWebhookRepoPushChangeCommitLinksComments(href);
    }
}
