package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repoupdated;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepository;

@Generated
public final class BitbucketCloudWebhookRepoUpdatedEventBuilder {

    private BitbucketCloudWebhookAccount actor;
    private BitbucketCloudWebhookRepository repository;
    private BitbucketCloudWebhookRepoUpdatedChanges changes;

    private BitbucketCloudWebhookRepoUpdatedEventBuilder() {}

    public static BitbucketCloudWebhookRepoUpdatedEventBuilder builder() {
        return new BitbucketCloudWebhookRepoUpdatedEventBuilder();
    }

    public static BitbucketCloudWebhookRepoUpdatedEventBuilder builder(final BitbucketCloudWebhookRepoUpdatedEvent from) {
        return new BitbucketCloudWebhookRepoUpdatedEventBuilder()
                .actor(from.actor())
                .repository(from.repository())
                .changes(from.changes());
    }

    public BitbucketCloudWebhookRepoUpdatedEventBuilder actor(final BitbucketCloudWebhookAccount actor) {
        this.actor = actor;
        return this;
    }

    public BitbucketCloudWebhookRepoUpdatedEventBuilder repository(final BitbucketCloudWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketCloudWebhookRepoUpdatedEventBuilder changes(final BitbucketCloudWebhookRepoUpdatedChanges changes) {
        this.changes = changes;
        return this;
    }

    public BitbucketCloudWebhookRepoUpdatedEvent build() {
        return new BitbucketCloudWebhookRepoUpdatedEvent(actor, repository, changes);
    }
}
