package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.projectupdated;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookProject;

@Generated
public final class BitbucketCloudWebhookProjectUpdatedEventBuilder {

    private BitbucketCloudWebhookAccount actor;
    private BitbucketCloudWebhookProject project;
    private BitbucketCloudWebhookProjectUpdatedChanges changes;

    private BitbucketCloudWebhookProjectUpdatedEventBuilder() {}

    public static BitbucketCloudWebhookProjectUpdatedEventBuilder builder() {
        return new BitbucketCloudWebhookProjectUpdatedEventBuilder();
    }

    public static BitbucketCloudWebhookProjectUpdatedEventBuilder builder(final BitbucketCloudWebhookProjectUpdatedEvent from) {
        return new BitbucketCloudWebhookProjectUpdatedEventBuilder()
                .actor(from.actor())
                .project(from.project())
                .changes(from.changes());
    }

    public BitbucketCloudWebhookProjectUpdatedEventBuilder actor(final BitbucketCloudWebhookAccount actor) {
        this.actor = actor;
        return this;
    }

    public BitbucketCloudWebhookProjectUpdatedEventBuilder project(final BitbucketCloudWebhookProject project) {
        this.project = project;
        return this;
    }

    public BitbucketCloudWebhookProjectUpdatedEventBuilder changes(final BitbucketCloudWebhookProjectUpdatedChanges changes) {
        this.changes = changes;
        return this;
    }

    public BitbucketCloudWebhookProjectUpdatedEvent build() {
        return new BitbucketCloudWebhookProjectUpdatedEvent(actor, project, changes);
    }
}
