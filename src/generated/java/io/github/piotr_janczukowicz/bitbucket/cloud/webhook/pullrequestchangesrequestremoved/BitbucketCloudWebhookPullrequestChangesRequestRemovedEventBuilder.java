package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestchangesrequestremoved;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequest;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepository;

@Generated
public final class BitbucketCloudWebhookPullrequestChangesRequestRemovedEventBuilder {

    private BitbucketCloudWebhookAccount actor;
    private BitbucketCloudWebhookPullrequest pullrequest;
    private BitbucketCloudWebhookRepository repository;
    private BitbucketCloudWebhookPullrequestChangesRequestRemovedChangesRequest changesRequest;

    private BitbucketCloudWebhookPullrequestChangesRequestRemovedEventBuilder() {}

    public static BitbucketCloudWebhookPullrequestChangesRequestRemovedEventBuilder builder() {
        return new BitbucketCloudWebhookPullrequestChangesRequestRemovedEventBuilder();
    }

    public static BitbucketCloudWebhookPullrequestChangesRequestRemovedEventBuilder builder(final BitbucketCloudWebhookPullrequestChangesRequestRemovedEvent from) {
        return new BitbucketCloudWebhookPullrequestChangesRequestRemovedEventBuilder()
                .actor(from.actor())
                .pullrequest(from.pullrequest())
                .repository(from.repository())
                .changesRequest(from.changesRequest());
    }

    public BitbucketCloudWebhookPullrequestChangesRequestRemovedEventBuilder actor(final BitbucketCloudWebhookAccount actor) {
        this.actor = actor;
        return this;
    }

    public BitbucketCloudWebhookPullrequestChangesRequestRemovedEventBuilder pullrequest(final BitbucketCloudWebhookPullrequest pullrequest) {
        this.pullrequest = pullrequest;
        return this;
    }

    public BitbucketCloudWebhookPullrequestChangesRequestRemovedEventBuilder repository(final BitbucketCloudWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketCloudWebhookPullrequestChangesRequestRemovedEventBuilder changesRequest(final BitbucketCloudWebhookPullrequestChangesRequestRemovedChangesRequest changesRequest) {
        this.changesRequest = changesRequest;
        return this;
    }

    public BitbucketCloudWebhookPullrequestChangesRequestRemovedEvent build() {
        return new BitbucketCloudWebhookPullrequestChangesRequestRemovedEvent(actor, pullrequest, repository, changesRequest);
    }
}
