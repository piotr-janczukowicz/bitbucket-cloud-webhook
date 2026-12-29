package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repoupdated;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoUpdatedChangesLinksBuilder {

    private BitbucketCloudWebhookRepoUpdatedChangesLinksNew newValue;
    private BitbucketCloudWebhookRepoUpdatedChangesLinksOld old;

    private BitbucketCloudWebhookRepoUpdatedChangesLinksBuilder() {}

    public static BitbucketCloudWebhookRepoUpdatedChangesLinksBuilder builder() {
        return new BitbucketCloudWebhookRepoUpdatedChangesLinksBuilder();
    }

    public static BitbucketCloudWebhookRepoUpdatedChangesLinksBuilder builder(final BitbucketCloudWebhookRepoUpdatedChangesLinks from) {
        return new BitbucketCloudWebhookRepoUpdatedChangesLinksBuilder()
                .newValue(from.newValue())
                .old(from.old());
    }

    public BitbucketCloudWebhookRepoUpdatedChangesLinksBuilder newValue(final BitbucketCloudWebhookRepoUpdatedChangesLinksNew newValue) {
        this.newValue = newValue;
        return this;
    }

    public BitbucketCloudWebhookRepoUpdatedChangesLinksBuilder old(final BitbucketCloudWebhookRepoUpdatedChangesLinksOld old) {
        this.old = old;
        return this;
    }

    public BitbucketCloudWebhookRepoUpdatedChangesLinks build() {
        return new BitbucketCloudWebhookRepoUpdatedChangesLinks(newValue, old);
    }
}
