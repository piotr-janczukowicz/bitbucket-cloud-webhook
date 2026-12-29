package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.issueupdated;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookIssueUpdatedChangesBuilder {

    private BitbucketCloudWebhookIssueUpdatedChangesStatus status;

    private BitbucketCloudWebhookIssueUpdatedChangesBuilder() {}

    public static BitbucketCloudWebhookIssueUpdatedChangesBuilder builder() {
        return new BitbucketCloudWebhookIssueUpdatedChangesBuilder();
    }

    public static BitbucketCloudWebhookIssueUpdatedChangesBuilder builder(final BitbucketCloudWebhookIssueUpdatedChanges from) {
        return new BitbucketCloudWebhookIssueUpdatedChangesBuilder()
                .status(from.status());
    }

    public BitbucketCloudWebhookIssueUpdatedChangesBuilder status(final BitbucketCloudWebhookIssueUpdatedChangesStatus status) {
        this.status = status;
        return this;
    }

    public BitbucketCloudWebhookIssueUpdatedChanges build() {
        return new BitbucketCloudWebhookIssueUpdatedChanges(status);
    }
}
