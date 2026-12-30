package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.projectupdated;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookProjectUpdatedChangesDescriptionBuilder {

    private String old;
    private String newValue;

    private BitbucketCloudWebhookProjectUpdatedChangesDescriptionBuilder() {}

    public static BitbucketCloudWebhookProjectUpdatedChangesDescriptionBuilder builder() {
        return new BitbucketCloudWebhookProjectUpdatedChangesDescriptionBuilder();
    }

    public static BitbucketCloudWebhookProjectUpdatedChangesDescriptionBuilder builder(final BitbucketCloudWebhookProjectUpdatedChangesDescription from) {
        return new BitbucketCloudWebhookProjectUpdatedChangesDescriptionBuilder()
                .old(from.old())
                .newValue(from.newValue());
    }

    public BitbucketCloudWebhookProjectUpdatedChangesDescriptionBuilder old(final String old) {
        this.old = old;
        return this;
    }

    public BitbucketCloudWebhookProjectUpdatedChangesDescriptionBuilder newValue(final String newValue) {
        this.newValue = newValue;
        return this;
    }

    public BitbucketCloudWebhookProjectUpdatedChangesDescription build() {
        return new BitbucketCloudWebhookProjectUpdatedChangesDescription(old, newValue);
    }
}
