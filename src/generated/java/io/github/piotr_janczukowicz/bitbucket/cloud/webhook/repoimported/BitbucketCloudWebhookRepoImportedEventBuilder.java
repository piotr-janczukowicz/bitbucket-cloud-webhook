package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repoimported;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepository;

@Generated
public final class BitbucketCloudWebhookRepoImportedEventBuilder {

    private BitbucketCloudWebhookAccount actor;
    private BitbucketCloudWebhookRepository repository;

    private BitbucketCloudWebhookRepoImportedEventBuilder() {}

    public static BitbucketCloudWebhookRepoImportedEventBuilder builder() {
        return new BitbucketCloudWebhookRepoImportedEventBuilder();
    }

    public static BitbucketCloudWebhookRepoImportedEventBuilder builder(final BitbucketCloudWebhookRepoImportedEvent from) {
        return new BitbucketCloudWebhookRepoImportedEventBuilder()
                .actor(from.actor())
                .repository(from.repository());
    }

    public BitbucketCloudWebhookRepoImportedEventBuilder actor(final BitbucketCloudWebhookAccount actor) {
        this.actor = actor;
        return this;
    }

    public BitbucketCloudWebhookRepoImportedEventBuilder repository(final BitbucketCloudWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketCloudWebhookRepoImportedEvent build() {
        return new BitbucketCloudWebhookRepoImportedEvent(actor, repository);
    }
}
