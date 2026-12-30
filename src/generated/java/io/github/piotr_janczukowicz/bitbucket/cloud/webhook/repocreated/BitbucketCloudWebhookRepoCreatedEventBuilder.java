package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repocreated;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepository;

@Generated
public final class BitbucketCloudWebhookRepoCreatedEventBuilder {

    private BitbucketCloudWebhookAccount actor;
    private BitbucketCloudWebhookRepository repository;

    private BitbucketCloudWebhookRepoCreatedEventBuilder() {}

    public static BitbucketCloudWebhookRepoCreatedEventBuilder builder() {
        return new BitbucketCloudWebhookRepoCreatedEventBuilder();
    }

    public static BitbucketCloudWebhookRepoCreatedEventBuilder builder(final BitbucketCloudWebhookRepoCreatedEvent from) {
        return new BitbucketCloudWebhookRepoCreatedEventBuilder()
                .actor(from.actor())
                .repository(from.repository());
    }

    public BitbucketCloudWebhookRepoCreatedEventBuilder actor(final BitbucketCloudWebhookAccount actor) {
        this.actor = actor;
        return this;
    }

    public BitbucketCloudWebhookRepoCreatedEventBuilder repository(final BitbucketCloudWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketCloudWebhookRepoCreatedEvent build() {
        return new BitbucketCloudWebhookRepoCreatedEvent(actor, repository);
    }
}
