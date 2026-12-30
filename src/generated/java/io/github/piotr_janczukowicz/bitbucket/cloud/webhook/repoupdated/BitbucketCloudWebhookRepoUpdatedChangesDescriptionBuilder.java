package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repoupdated;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoUpdatedChangesDescriptionBuilder {

    private String newValue;
    private String old;

    private BitbucketCloudWebhookRepoUpdatedChangesDescriptionBuilder() {}

    public static BitbucketCloudWebhookRepoUpdatedChangesDescriptionBuilder builder() {
        return new BitbucketCloudWebhookRepoUpdatedChangesDescriptionBuilder();
    }

    public static BitbucketCloudWebhookRepoUpdatedChangesDescriptionBuilder builder(final BitbucketCloudWebhookRepoUpdatedChangesDescription from) {
        return new BitbucketCloudWebhookRepoUpdatedChangesDescriptionBuilder()
                .newValue(from.newValue())
                .old(from.old());
    }

    public BitbucketCloudWebhookRepoUpdatedChangesDescriptionBuilder newValue(final String newValue) {
        this.newValue = newValue;
        return this;
    }

    public BitbucketCloudWebhookRepoUpdatedChangesDescriptionBuilder old(final String old) {
        this.old = old;
        return this;
    }

    public BitbucketCloudWebhookRepoUpdatedChangesDescription build() {
        return new BitbucketCloudWebhookRepoUpdatedChangesDescription(newValue, old);
    }
}
