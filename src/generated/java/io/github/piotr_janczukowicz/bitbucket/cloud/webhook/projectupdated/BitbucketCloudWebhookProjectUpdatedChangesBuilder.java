package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.projectupdated;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookProjectUpdatedChangesBuilder {

    private BitbucketCloudWebhookProjectUpdatedChangesDescription description;

    private BitbucketCloudWebhookProjectUpdatedChangesBuilder() {}

    public static BitbucketCloudWebhookProjectUpdatedChangesBuilder builder() {
        return new BitbucketCloudWebhookProjectUpdatedChangesBuilder();
    }

    public static BitbucketCloudWebhookProjectUpdatedChangesBuilder builder(final BitbucketCloudWebhookProjectUpdatedChanges from) {
        return new BitbucketCloudWebhookProjectUpdatedChangesBuilder()
                .description(from.description());
    }

    public BitbucketCloudWebhookProjectUpdatedChangesBuilder description(final BitbucketCloudWebhookProjectUpdatedChangesDescription description) {
        this.description = description;
        return this;
    }

    public BitbucketCloudWebhookProjectUpdatedChanges build() {
        return new BitbucketCloudWebhookProjectUpdatedChanges(description);
    }
}
