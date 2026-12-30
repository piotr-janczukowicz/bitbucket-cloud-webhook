package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repoupdated;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoUpdatedChangesFullNameBuilder {

    private String newValue;
    private String old;

    private BitbucketCloudWebhookRepoUpdatedChangesFullNameBuilder() {}

    public static BitbucketCloudWebhookRepoUpdatedChangesFullNameBuilder builder() {
        return new BitbucketCloudWebhookRepoUpdatedChangesFullNameBuilder();
    }

    public static BitbucketCloudWebhookRepoUpdatedChangesFullNameBuilder builder(final BitbucketCloudWebhookRepoUpdatedChangesFullName from) {
        return new BitbucketCloudWebhookRepoUpdatedChangesFullNameBuilder()
                .newValue(from.newValue())
                .old(from.old());
    }

    public BitbucketCloudWebhookRepoUpdatedChangesFullNameBuilder newValue(final String newValue) {
        this.newValue = newValue;
        return this;
    }

    public BitbucketCloudWebhookRepoUpdatedChangesFullNameBuilder old(final String old) {
        this.old = old;
        return this;
    }

    public BitbucketCloudWebhookRepoUpdatedChangesFullName build() {
        return new BitbucketCloudWebhookRepoUpdatedChangesFullName(newValue, old);
    }
}
