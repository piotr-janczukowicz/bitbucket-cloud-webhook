package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repocommitstatusupdated;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookCommitstatus;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepository;

@Generated
public final class BitbucketCloudWebhookRepoCommitStatusUpdatedEventBuilder {

    private BitbucketCloudWebhookAccount actor;
    private BitbucketCloudWebhookRepository repository;
    private BitbucketCloudWebhookCommitstatus commitStatus;

    private BitbucketCloudWebhookRepoCommitStatusUpdatedEventBuilder() {}

    public static BitbucketCloudWebhookRepoCommitStatusUpdatedEventBuilder builder() {
        return new BitbucketCloudWebhookRepoCommitStatusUpdatedEventBuilder();
    }

    public static BitbucketCloudWebhookRepoCommitStatusUpdatedEventBuilder builder(final BitbucketCloudWebhookRepoCommitStatusUpdatedEvent from) {
        return new BitbucketCloudWebhookRepoCommitStatusUpdatedEventBuilder()
                .actor(from.actor())
                .repository(from.repository())
                .commitStatus(from.commitStatus());
    }

    public BitbucketCloudWebhookRepoCommitStatusUpdatedEventBuilder actor(final BitbucketCloudWebhookAccount actor) {
        this.actor = actor;
        return this;
    }

    public BitbucketCloudWebhookRepoCommitStatusUpdatedEventBuilder repository(final BitbucketCloudWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketCloudWebhookRepoCommitStatusUpdatedEventBuilder commitStatus(final BitbucketCloudWebhookCommitstatus commitStatus) {
        this.commitStatus = commitStatus;
        return this;
    }

    public BitbucketCloudWebhookRepoCommitStatusUpdatedEvent build() {
        return new BitbucketCloudWebhookRepoCommitStatusUpdatedEvent(actor, repository, commitStatus);
    }
}
