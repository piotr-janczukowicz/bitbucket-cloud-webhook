package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repoupdated;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoUpdatedChangesWebsiteBuilder {

    private String newValue;
    private String old;

    private BitbucketCloudWebhookRepoUpdatedChangesWebsiteBuilder() {}

    public static BitbucketCloudWebhookRepoUpdatedChangesWebsiteBuilder builder() {
        return new BitbucketCloudWebhookRepoUpdatedChangesWebsiteBuilder();
    }

    public static BitbucketCloudWebhookRepoUpdatedChangesWebsiteBuilder builder(final BitbucketCloudWebhookRepoUpdatedChangesWebsite from) {
        return new BitbucketCloudWebhookRepoUpdatedChangesWebsiteBuilder()
                .newValue(from.newValue())
                .old(from.old());
    }

    public BitbucketCloudWebhookRepoUpdatedChangesWebsiteBuilder newValue(final String newValue) {
        this.newValue = newValue;
        return this;
    }

    public BitbucketCloudWebhookRepoUpdatedChangesWebsiteBuilder old(final String old) {
        this.old = old;
        return this;
    }

    public BitbucketCloudWebhookRepoUpdatedChangesWebsite build() {
        return new BitbucketCloudWebhookRepoUpdatedChangesWebsite(newValue, old);
    }
}
