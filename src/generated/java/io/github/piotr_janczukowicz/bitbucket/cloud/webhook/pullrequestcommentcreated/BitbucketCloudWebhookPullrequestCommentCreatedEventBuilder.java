package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcommentcreated;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequest;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequestComment;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepository;

@Generated
public final class BitbucketCloudWebhookPullrequestCommentCreatedEventBuilder {

    private BitbucketCloudWebhookAccount actor;
    private BitbucketCloudWebhookRepository repository;
    private BitbucketCloudWebhookPullrequest pullrequest;
    private BitbucketCloudWebhookPullrequestComment comment;

    private BitbucketCloudWebhookPullrequestCommentCreatedEventBuilder() {}

    public static BitbucketCloudWebhookPullrequestCommentCreatedEventBuilder builder() {
        return new BitbucketCloudWebhookPullrequestCommentCreatedEventBuilder();
    }

    public static BitbucketCloudWebhookPullrequestCommentCreatedEventBuilder builder(final BitbucketCloudWebhookPullrequestCommentCreatedEvent from) {
        return new BitbucketCloudWebhookPullrequestCommentCreatedEventBuilder()
                .actor(from.actor())
                .repository(from.repository())
                .pullrequest(from.pullrequest())
                .comment(from.comment());
    }

    public BitbucketCloudWebhookPullrequestCommentCreatedEventBuilder actor(final BitbucketCloudWebhookAccount actor) {
        this.actor = actor;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentCreatedEventBuilder repository(final BitbucketCloudWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentCreatedEventBuilder pullrequest(final BitbucketCloudWebhookPullrequest pullrequest) {
        this.pullrequest = pullrequest;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentCreatedEventBuilder comment(final BitbucketCloudWebhookPullrequestComment comment) {
        this.comment = comment;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentCreatedEvent build() {
        return new BitbucketCloudWebhookPullrequestCommentCreatedEvent(actor, repository, pullrequest, comment);
    }
}
