package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repodeleted;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepository;

@Generated
public final class BitbucketCloudWebhookRepoDeletedEventBuilder {

    private BitbucketCloudWebhookRepository repository;
    private BitbucketCloudWebhookAccount actor;

    private BitbucketCloudWebhookRepoDeletedEventBuilder() {}

    public static BitbucketCloudWebhookRepoDeletedEventBuilder builder() {
        return new BitbucketCloudWebhookRepoDeletedEventBuilder();
    }

    public static BitbucketCloudWebhookRepoDeletedEventBuilder builder(final BitbucketCloudWebhookRepoDeletedEvent from) {
        return new BitbucketCloudWebhookRepoDeletedEventBuilder()
                .repository(from.repository())
                .actor(from.actor());
    }

    public BitbucketCloudWebhookRepoDeletedEventBuilder repository(final BitbucketCloudWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketCloudWebhookRepoDeletedEventBuilder actor(final BitbucketCloudWebhookAccount actor) {
        this.actor = actor;
        return this;
    }

    public BitbucketCloudWebhookRepoDeletedEvent build() {
        return new BitbucketCloudWebhookRepoDeletedEvent(repository, actor);
    }
}
