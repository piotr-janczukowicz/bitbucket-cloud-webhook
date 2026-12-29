package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repocommitstatuscreated;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookCommitstatus;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepository;

@Generated
public final class BitbucketCloudWebhookRepoCommitStatusCreatedEventBuilder {

    private BitbucketCloudWebhookAccount actor;
    private BitbucketCloudWebhookRepository repository;
    private BitbucketCloudWebhookCommitstatus commitStatus;

    private BitbucketCloudWebhookRepoCommitStatusCreatedEventBuilder() {}

    public static BitbucketCloudWebhookRepoCommitStatusCreatedEventBuilder builder() {
        return new BitbucketCloudWebhookRepoCommitStatusCreatedEventBuilder();
    }

    public static BitbucketCloudWebhookRepoCommitStatusCreatedEventBuilder builder(final BitbucketCloudWebhookRepoCommitStatusCreatedEvent from) {
        return new BitbucketCloudWebhookRepoCommitStatusCreatedEventBuilder()
                .actor(from.actor())
                .repository(from.repository())
                .commitStatus(from.commitStatus());
    }

    public BitbucketCloudWebhookRepoCommitStatusCreatedEventBuilder actor(final BitbucketCloudWebhookAccount actor) {
        this.actor = actor;
        return this;
    }

    public BitbucketCloudWebhookRepoCommitStatusCreatedEventBuilder repository(final BitbucketCloudWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketCloudWebhookRepoCommitStatusCreatedEventBuilder commitStatus(final BitbucketCloudWebhookCommitstatus commitStatus) {
        this.commitStatus = commitStatus;
        return this;
    }

    public BitbucketCloudWebhookRepoCommitStatusCreatedEvent build() {
        return new BitbucketCloudWebhookRepoCommitStatusCreatedEvent(actor, repository, commitStatus);
    }
}
