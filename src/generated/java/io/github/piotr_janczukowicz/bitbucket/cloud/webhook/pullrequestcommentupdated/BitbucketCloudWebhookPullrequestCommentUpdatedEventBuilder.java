package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcommentupdated;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequest;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequestComment;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepository;

@Generated
public final class BitbucketCloudWebhookPullrequestCommentUpdatedEventBuilder {

    private BitbucketCloudWebhookAccount actor;
    private BitbucketCloudWebhookRepository repository;
    private BitbucketCloudWebhookPullrequest pullrequest;
    private BitbucketCloudWebhookPullrequestComment comment;

    private BitbucketCloudWebhookPullrequestCommentUpdatedEventBuilder() {}

    public static BitbucketCloudWebhookPullrequestCommentUpdatedEventBuilder builder() {
        return new BitbucketCloudWebhookPullrequestCommentUpdatedEventBuilder();
    }

    public static BitbucketCloudWebhookPullrequestCommentUpdatedEventBuilder builder(final BitbucketCloudWebhookPullrequestCommentUpdatedEvent from) {
        return new BitbucketCloudWebhookPullrequestCommentUpdatedEventBuilder()
                .actor(from.actor())
                .repository(from.repository())
                .pullrequest(from.pullrequest())
                .comment(from.comment());
    }

    public BitbucketCloudWebhookPullrequestCommentUpdatedEventBuilder actor(final BitbucketCloudWebhookAccount actor) {
        this.actor = actor;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentUpdatedEventBuilder repository(final BitbucketCloudWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentUpdatedEventBuilder pullrequest(final BitbucketCloudWebhookPullrequest pullrequest) {
        this.pullrequest = pullrequest;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentUpdatedEventBuilder comment(final BitbucketCloudWebhookPullrequestComment comment) {
        this.comment = comment;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentUpdatedEvent build() {
        return new BitbucketCloudWebhookPullrequestCommentUpdatedEvent(actor, repository, pullrequest, comment);
    }
}
