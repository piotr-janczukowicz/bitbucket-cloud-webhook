package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repoupdated;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoUpdatedChangesLinksOldSelfBuilder {

    private String href;

    private BitbucketCloudWebhookRepoUpdatedChangesLinksOldSelfBuilder() {}

    public static BitbucketCloudWebhookRepoUpdatedChangesLinksOldSelfBuilder builder() {
        return new BitbucketCloudWebhookRepoUpdatedChangesLinksOldSelfBuilder();
    }

    public static BitbucketCloudWebhookRepoUpdatedChangesLinksOldSelfBuilder builder(final BitbucketCloudWebhookRepoUpdatedChangesLinksOldSelf from) {
        return new BitbucketCloudWebhookRepoUpdatedChangesLinksOldSelfBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoUpdatedChangesLinksOldSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoUpdatedChangesLinksOldSelf build() {
        return new BitbucketCloudWebhookRepoUpdatedChangesLinksOldSelf(href);
    }
}
