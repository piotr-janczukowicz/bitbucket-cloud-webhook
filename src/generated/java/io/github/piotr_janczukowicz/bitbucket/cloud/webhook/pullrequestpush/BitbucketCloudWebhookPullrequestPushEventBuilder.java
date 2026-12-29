package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestpush;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequest;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepository;

@Generated
public final class BitbucketCloudWebhookPullrequestPushEventBuilder {

    private BitbucketCloudWebhookAccount actor;
    private BitbucketCloudWebhookPullrequest pullrequest;
    private BitbucketCloudWebhookRepository repository;

    private BitbucketCloudWebhookPullrequestPushEventBuilder() {}

    public static BitbucketCloudWebhookPullrequestPushEventBuilder builder() {
        return new BitbucketCloudWebhookPullrequestPushEventBuilder();
    }

    public static BitbucketCloudWebhookPullrequestPushEventBuilder builder(final BitbucketCloudWebhookPullrequestPushEvent from) {
        return new BitbucketCloudWebhookPullrequestPushEventBuilder()
                .actor(from.actor())
                .pullrequest(from.pullrequest())
                .repository(from.repository());
    }

    public BitbucketCloudWebhookPullrequestPushEventBuilder actor(final BitbucketCloudWebhookAccount actor) {
        this.actor = actor;
        return this;
    }

    public BitbucketCloudWebhookPullrequestPushEventBuilder pullrequest(final BitbucketCloudWebhookPullrequest pullrequest) {
        this.pullrequest = pullrequest;
        return this;
    }

    public BitbucketCloudWebhookPullrequestPushEventBuilder repository(final BitbucketCloudWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketCloudWebhookPullrequestPushEvent build() {
        return new BitbucketCloudWebhookPullrequestPushEvent(actor, pullrequest, repository);
    }
}
