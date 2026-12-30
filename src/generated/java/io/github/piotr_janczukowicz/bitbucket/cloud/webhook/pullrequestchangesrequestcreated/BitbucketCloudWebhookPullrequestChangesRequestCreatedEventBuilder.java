package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestchangesrequestcreated;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequest;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepository;

@Generated
public final class BitbucketCloudWebhookPullrequestChangesRequestCreatedEventBuilder {

    private BitbucketCloudWebhookAccount actor;
    private BitbucketCloudWebhookPullrequest pullrequest;
    private BitbucketCloudWebhookRepository repository;
    private BitbucketCloudWebhookPullrequestChangesRequestCreatedChangesRequest changesRequest;

    private BitbucketCloudWebhookPullrequestChangesRequestCreatedEventBuilder() {}

    public static BitbucketCloudWebhookPullrequestChangesRequestCreatedEventBuilder builder() {
        return new BitbucketCloudWebhookPullrequestChangesRequestCreatedEventBuilder();
    }

    public static BitbucketCloudWebhookPullrequestChangesRequestCreatedEventBuilder builder(final BitbucketCloudWebhookPullrequestChangesRequestCreatedEvent from) {
        return new BitbucketCloudWebhookPullrequestChangesRequestCreatedEventBuilder()
                .actor(from.actor())
                .pullrequest(from.pullrequest())
                .repository(from.repository())
                .changesRequest(from.changesRequest());
    }

    public BitbucketCloudWebhookPullrequestChangesRequestCreatedEventBuilder actor(final BitbucketCloudWebhookAccount actor) {
        this.actor = actor;
        return this;
    }

    public BitbucketCloudWebhookPullrequestChangesRequestCreatedEventBuilder pullrequest(final BitbucketCloudWebhookPullrequest pullrequest) {
        this.pullrequest = pullrequest;
        return this;
    }

    public BitbucketCloudWebhookPullrequestChangesRequestCreatedEventBuilder repository(final BitbucketCloudWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketCloudWebhookPullrequestChangesRequestCreatedEventBuilder changesRequest(final BitbucketCloudWebhookPullrequestChangesRequestCreatedChangesRequest changesRequest) {
        this.changesRequest = changesRequest;
        return this;
    }

    public BitbucketCloudWebhookPullrequestChangesRequestCreatedEvent build() {
        return new BitbucketCloudWebhookPullrequestChangesRequestCreatedEvent(actor, pullrequest, repository, changesRequest);
    }
}
