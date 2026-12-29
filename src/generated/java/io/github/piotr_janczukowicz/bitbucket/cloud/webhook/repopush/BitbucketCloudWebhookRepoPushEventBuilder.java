package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepository;

@Generated
public final class BitbucketCloudWebhookRepoPushEventBuilder {

    private BitbucketCloudWebhookAccount actor;
    private BitbucketCloudWebhookRepository repository;
    private BitbucketCloudWebhookRepoPush push;

    private BitbucketCloudWebhookRepoPushEventBuilder() {}

    public static BitbucketCloudWebhookRepoPushEventBuilder builder() {
        return new BitbucketCloudWebhookRepoPushEventBuilder();
    }

    public static BitbucketCloudWebhookRepoPushEventBuilder builder(final BitbucketCloudWebhookRepoPushEvent from) {
        return new BitbucketCloudWebhookRepoPushEventBuilder()
                .actor(from.actor())
                .repository(from.repository())
                .push(from.push());
    }

    public BitbucketCloudWebhookRepoPushEventBuilder actor(final BitbucketCloudWebhookAccount actor) {
        this.actor = actor;
        return this;
    }

    public BitbucketCloudWebhookRepoPushEventBuilder repository(final BitbucketCloudWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketCloudWebhookRepoPushEventBuilder push(final BitbucketCloudWebhookRepoPush push) {
        this.push = push;
        return this;
    }

    public BitbucketCloudWebhookRepoPushEvent build() {
        return new BitbucketCloudWebhookRepoPushEvent(actor, repository, push);
    }
}
