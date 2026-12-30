package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repofork;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepository;

@Generated
public final class BitbucketCloudWebhookRepoForkEventBuilder {

    private BitbucketCloudWebhookAccount actor;
    private BitbucketCloudWebhookRepository repository;
    private BitbucketCloudWebhookRepository fork;

    private BitbucketCloudWebhookRepoForkEventBuilder() {}

    public static BitbucketCloudWebhookRepoForkEventBuilder builder() {
        return new BitbucketCloudWebhookRepoForkEventBuilder();
    }

    public static BitbucketCloudWebhookRepoForkEventBuilder builder(final BitbucketCloudWebhookRepoForkEvent from) {
        return new BitbucketCloudWebhookRepoForkEventBuilder()
                .actor(from.actor())
                .repository(from.repository())
                .fork(from.fork());
    }

    public BitbucketCloudWebhookRepoForkEventBuilder actor(final BitbucketCloudWebhookAccount actor) {
        this.actor = actor;
        return this;
    }

    public BitbucketCloudWebhookRepoForkEventBuilder repository(final BitbucketCloudWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketCloudWebhookRepoForkEventBuilder fork(final BitbucketCloudWebhookRepository fork) {
        this.fork = fork;
        return this;
    }

    public BitbucketCloudWebhookRepoForkEvent build() {
        return new BitbucketCloudWebhookRepoForkEvent(actor, repository, fork);
    }
}
