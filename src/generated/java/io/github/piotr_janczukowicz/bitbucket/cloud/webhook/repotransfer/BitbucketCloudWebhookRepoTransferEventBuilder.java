package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repotransfer;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepository;

@Generated
public final class BitbucketCloudWebhookRepoTransferEventBuilder {

    private BitbucketCloudWebhookAccount actor;
    private BitbucketCloudWebhookRepository repository;
    private BitbucketCloudWebhookWorkspace previousWorkspace;

    private BitbucketCloudWebhookRepoTransferEventBuilder() {}

    public static BitbucketCloudWebhookRepoTransferEventBuilder builder() {
        return new BitbucketCloudWebhookRepoTransferEventBuilder();
    }

    public static BitbucketCloudWebhookRepoTransferEventBuilder builder(final BitbucketCloudWebhookRepoTransferEvent from) {
        return new BitbucketCloudWebhookRepoTransferEventBuilder()
                .actor(from.actor())
                .repository(from.repository())
                .previousWorkspace(from.previousWorkspace());
    }

    public BitbucketCloudWebhookRepoTransferEventBuilder actor(final BitbucketCloudWebhookAccount actor) {
        this.actor = actor;
        return this;
    }

    public BitbucketCloudWebhookRepoTransferEventBuilder repository(final BitbucketCloudWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketCloudWebhookRepoTransferEventBuilder previousWorkspace(final BitbucketCloudWebhookWorkspace previousWorkspace) {
        this.previousWorkspace = previousWorkspace;
        return this;
    }

    public BitbucketCloudWebhookRepoTransferEvent build() {
        return new BitbucketCloudWebhookRepoTransferEvent(actor, repository, previousWorkspace);
    }
}
