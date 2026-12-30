package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeCommitParentLinksSelfBuilder {

    private String href;

    private BitbucketCloudWebhookRepoPushChangeCommitParentLinksSelfBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeCommitParentLinksSelfBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeCommitParentLinksSelfBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeCommitParentLinksSelfBuilder builder(final BitbucketCloudWebhookRepoPushChangeCommitParentLinksSelf from) {
        return new BitbucketCloudWebhookRepoPushChangeCommitParentLinksSelfBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoPushChangeCommitParentLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeCommitParentLinksSelf build() {
        return new BitbucketCloudWebhookRepoPushChangeCommitParentLinksSelf(href);
    }
}
