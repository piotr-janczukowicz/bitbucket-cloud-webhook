package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestupdated;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequest;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepository;

@Generated
public final class BitbucketCloudWebhookPullrequestUpdatedEventBuilder {

    private BitbucketCloudWebhookAccount actor;
    private BitbucketCloudWebhookPullrequest pullrequest;
    private BitbucketCloudWebhookRepository repository;

    private BitbucketCloudWebhookPullrequestUpdatedEventBuilder() {}

    public static BitbucketCloudWebhookPullrequestUpdatedEventBuilder builder() {
        return new BitbucketCloudWebhookPullrequestUpdatedEventBuilder();
    }

    public static BitbucketCloudWebhookPullrequestUpdatedEventBuilder builder(final BitbucketCloudWebhookPullrequestUpdatedEvent from) {
        return new BitbucketCloudWebhookPullrequestUpdatedEventBuilder()
                .actor(from.actor())
                .pullrequest(from.pullrequest())
                .repository(from.repository());
    }

    public BitbucketCloudWebhookPullrequestUpdatedEventBuilder actor(final BitbucketCloudWebhookAccount actor) {
        this.actor = actor;
        return this;
    }

    public BitbucketCloudWebhookPullrequestUpdatedEventBuilder pullrequest(final BitbucketCloudWebhookPullrequest pullrequest) {
        this.pullrequest = pullrequest;
        return this;
    }

    public BitbucketCloudWebhookPullrequestUpdatedEventBuilder repository(final BitbucketCloudWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketCloudWebhookPullrequestUpdatedEvent build() {
        return new BitbucketCloudWebhookPullrequestUpdatedEvent(actor, pullrequest, repository);
    }
}
