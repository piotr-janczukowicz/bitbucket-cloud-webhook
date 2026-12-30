package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repoupdated;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoUpdatedChangesNameBuilder {

    private String newValue;
    private String old;

    private BitbucketCloudWebhookRepoUpdatedChangesNameBuilder() {}

    public static BitbucketCloudWebhookRepoUpdatedChangesNameBuilder builder() {
        return new BitbucketCloudWebhookRepoUpdatedChangesNameBuilder();
    }

    public static BitbucketCloudWebhookRepoUpdatedChangesNameBuilder builder(final BitbucketCloudWebhookRepoUpdatedChangesName from) {
        return new BitbucketCloudWebhookRepoUpdatedChangesNameBuilder()
                .newValue(from.newValue())
                .old(from.old());
    }

    public BitbucketCloudWebhookRepoUpdatedChangesNameBuilder newValue(final String newValue) {
        this.newValue = newValue;
        return this;
    }

    public BitbucketCloudWebhookRepoUpdatedChangesNameBuilder old(final String old) {
        this.old = old;
        return this;
    }

    public BitbucketCloudWebhookRepoUpdatedChangesName build() {
        return new BitbucketCloudWebhookRepoUpdatedChangesName(newValue, old);
    }
}
