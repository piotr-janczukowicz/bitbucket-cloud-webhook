package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestfulfilled;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequest;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepository;

@Generated
public final class BitbucketCloudWebhookPullrequestFulfilledEventBuilder {

    private BitbucketCloudWebhookAccount actor;
    private BitbucketCloudWebhookPullrequest pullrequest;
    private BitbucketCloudWebhookRepository repository;

    private BitbucketCloudWebhookPullrequestFulfilledEventBuilder() {}

    public static BitbucketCloudWebhookPullrequestFulfilledEventBuilder builder() {
        return new BitbucketCloudWebhookPullrequestFulfilledEventBuilder();
    }

    public static BitbucketCloudWebhookPullrequestFulfilledEventBuilder builder(final BitbucketCloudWebhookPullrequestFulfilledEvent from) {
        return new BitbucketCloudWebhookPullrequestFulfilledEventBuilder()
                .actor(from.actor())
                .pullrequest(from.pullrequest())
                .repository(from.repository());
    }

    public BitbucketCloudWebhookPullrequestFulfilledEventBuilder actor(final BitbucketCloudWebhookAccount actor) {
        this.actor = actor;
        return this;
    }

    public BitbucketCloudWebhookPullrequestFulfilledEventBuilder pullrequest(final BitbucketCloudWebhookPullrequest pullrequest) {
        this.pullrequest = pullrequest;
        return this;
    }

    public BitbucketCloudWebhookPullrequestFulfilledEventBuilder repository(final BitbucketCloudWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketCloudWebhookPullrequestFulfilledEvent build() {
        return new BitbucketCloudWebhookPullrequestFulfilledEvent(actor, pullrequest, repository);
    }
}
