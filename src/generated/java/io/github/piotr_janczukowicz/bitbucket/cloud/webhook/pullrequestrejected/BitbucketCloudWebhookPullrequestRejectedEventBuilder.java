package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestrejected;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequest;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepository;

@Generated
public final class BitbucketCloudWebhookPullrequestRejectedEventBuilder {

    private BitbucketCloudWebhookAccount actor;
    private BitbucketCloudWebhookPullrequest pullrequest;
    private BitbucketCloudWebhookRepository repository;

    private BitbucketCloudWebhookPullrequestRejectedEventBuilder() {}

    public static BitbucketCloudWebhookPullrequestRejectedEventBuilder builder() {
        return new BitbucketCloudWebhookPullrequestRejectedEventBuilder();
    }

    public static BitbucketCloudWebhookPullrequestRejectedEventBuilder builder(final BitbucketCloudWebhookPullrequestRejectedEvent from) {
        return new BitbucketCloudWebhookPullrequestRejectedEventBuilder()
                .actor(from.actor())
                .pullrequest(from.pullrequest())
                .repository(from.repository());
    }

    public BitbucketCloudWebhookPullrequestRejectedEventBuilder actor(final BitbucketCloudWebhookAccount actor) {
        this.actor = actor;
        return this;
    }

    public BitbucketCloudWebhookPullrequestRejectedEventBuilder pullrequest(final BitbucketCloudWebhookPullrequest pullrequest) {
        this.pullrequest = pullrequest;
        return this;
    }

    public BitbucketCloudWebhookPullrequestRejectedEventBuilder repository(final BitbucketCloudWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketCloudWebhookPullrequestRejectedEvent build() {
        return new BitbucketCloudWebhookPullrequestRejectedEvent(actor, pullrequest, repository);
    }
}
