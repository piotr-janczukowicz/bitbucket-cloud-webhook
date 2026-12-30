package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestapproved;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequest;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepository;

@Generated
public final class BitbucketCloudWebhookPullrequestApprovedEventBuilder {

    private BitbucketCloudWebhookAccount actor;
    private BitbucketCloudWebhookPullrequest pullrequest;
    private BitbucketCloudWebhookRepository repository;
    private BitbucketCloudWebhookPullrequestApprovedApproval approval;

    private BitbucketCloudWebhookPullrequestApprovedEventBuilder() {}

    public static BitbucketCloudWebhookPullrequestApprovedEventBuilder builder() {
        return new BitbucketCloudWebhookPullrequestApprovedEventBuilder();
    }

    public static BitbucketCloudWebhookPullrequestApprovedEventBuilder builder(final BitbucketCloudWebhookPullrequestApprovedEvent from) {
        return new BitbucketCloudWebhookPullrequestApprovedEventBuilder()
                .actor(from.actor())
                .pullrequest(from.pullrequest())
                .repository(from.repository())
                .approval(from.approval());
    }

    public BitbucketCloudWebhookPullrequestApprovedEventBuilder actor(final BitbucketCloudWebhookAccount actor) {
        this.actor = actor;
        return this;
    }

    public BitbucketCloudWebhookPullrequestApprovedEventBuilder pullrequest(final BitbucketCloudWebhookPullrequest pullrequest) {
        this.pullrequest = pullrequest;
        return this;
    }

    public BitbucketCloudWebhookPullrequestApprovedEventBuilder repository(final BitbucketCloudWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketCloudWebhookPullrequestApprovedEventBuilder approval(final BitbucketCloudWebhookPullrequestApprovedApproval approval) {
        this.approval = approval;
        return this;
    }

    public BitbucketCloudWebhookPullrequestApprovedEvent build() {
        return new BitbucketCloudWebhookPullrequestApprovedEvent(actor, pullrequest, repository, approval);
    }
}
