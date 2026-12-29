package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcreated;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequest;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepository;

@Generated
public final class BitbucketCloudWebhookPullrequestCreatedEventBuilder {

    private BitbucketCloudWebhookAccount actor;
    private BitbucketCloudWebhookPullrequest pullrequest;
    private BitbucketCloudWebhookRepository repository;

    private BitbucketCloudWebhookPullrequestCreatedEventBuilder() {}

    public static BitbucketCloudWebhookPullrequestCreatedEventBuilder builder() {
        return new BitbucketCloudWebhookPullrequestCreatedEventBuilder();
    }

    public static BitbucketCloudWebhookPullrequestCreatedEventBuilder builder(final BitbucketCloudWebhookPullrequestCreatedEvent from) {
        return new BitbucketCloudWebhookPullrequestCreatedEventBuilder()
                .actor(from.actor())
                .pullrequest(from.pullrequest())
                .repository(from.repository());
    }

    public BitbucketCloudWebhookPullrequestCreatedEventBuilder actor(final BitbucketCloudWebhookAccount actor) {
        this.actor = actor;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCreatedEventBuilder pullrequest(final BitbucketCloudWebhookPullrequest pullrequest) {
        this.pullrequest = pullrequest;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCreatedEventBuilder repository(final BitbucketCloudWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCreatedEvent build() {
        return new BitbucketCloudWebhookPullrequestCreatedEvent(actor, pullrequest, repository);
    }
}
