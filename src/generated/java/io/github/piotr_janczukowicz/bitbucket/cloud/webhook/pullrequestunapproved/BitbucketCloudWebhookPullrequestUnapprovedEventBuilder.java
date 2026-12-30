package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestunapproved;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequest;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepository;

@Generated
public final class BitbucketCloudWebhookPullrequestUnapprovedEventBuilder {

    private BitbucketCloudWebhookAccount actor;
    private BitbucketCloudWebhookPullrequest pullrequest;
    private BitbucketCloudWebhookRepository repository;
    private BitbucketCloudWebhookPullrequestUnapprovedApproval approval;

    private BitbucketCloudWebhookPullrequestUnapprovedEventBuilder() {}

    public static BitbucketCloudWebhookPullrequestUnapprovedEventBuilder builder() {
        return new BitbucketCloudWebhookPullrequestUnapprovedEventBuilder();
    }

    public static BitbucketCloudWebhookPullrequestUnapprovedEventBuilder builder(final BitbucketCloudWebhookPullrequestUnapprovedEvent from) {
        return new BitbucketCloudWebhookPullrequestUnapprovedEventBuilder()
                .actor(from.actor())
                .pullrequest(from.pullrequest())
                .repository(from.repository())
                .approval(from.approval());
    }

    public BitbucketCloudWebhookPullrequestUnapprovedEventBuilder actor(final BitbucketCloudWebhookAccount actor) {
        this.actor = actor;
        return this;
    }

    public BitbucketCloudWebhookPullrequestUnapprovedEventBuilder pullrequest(final BitbucketCloudWebhookPullrequest pullrequest) {
        this.pullrequest = pullrequest;
        return this;
    }

    public BitbucketCloudWebhookPullrequestUnapprovedEventBuilder repository(final BitbucketCloudWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketCloudWebhookPullrequestUnapprovedEventBuilder approval(final BitbucketCloudWebhookPullrequestUnapprovedApproval approval) {
        this.approval = approval;
        return this;
    }

    public BitbucketCloudWebhookPullrequestUnapprovedEvent build() {
        return new BitbucketCloudWebhookPullrequestUnapprovedEvent(actor, pullrequest, repository, approval);
    }
}
