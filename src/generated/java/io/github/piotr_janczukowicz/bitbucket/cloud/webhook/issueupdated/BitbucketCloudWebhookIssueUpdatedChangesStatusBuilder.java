package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.issueupdated;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookIssueUpdatedChangesStatusBuilder {

    private String old;
    private String newValue;

    private BitbucketCloudWebhookIssueUpdatedChangesStatusBuilder() {}

    public static BitbucketCloudWebhookIssueUpdatedChangesStatusBuilder builder() {
        return new BitbucketCloudWebhookIssueUpdatedChangesStatusBuilder();
    }

    public static BitbucketCloudWebhookIssueUpdatedChangesStatusBuilder builder(final BitbucketCloudWebhookIssueUpdatedChangesStatus from) {
        return new BitbucketCloudWebhookIssueUpdatedChangesStatusBuilder()
                .old(from.old())
                .newValue(from.newValue());
    }

    public BitbucketCloudWebhookIssueUpdatedChangesStatusBuilder old(final String old) {
        this.old = old;
        return this;
    }

    public BitbucketCloudWebhookIssueUpdatedChangesStatusBuilder newValue(final String newValue) {
        this.newValue = newValue;
        return this;
    }

    public BitbucketCloudWebhookIssueUpdatedChangesStatus build() {
        return new BitbucketCloudWebhookIssueUpdatedChangesStatus(old, newValue);
    }
}
