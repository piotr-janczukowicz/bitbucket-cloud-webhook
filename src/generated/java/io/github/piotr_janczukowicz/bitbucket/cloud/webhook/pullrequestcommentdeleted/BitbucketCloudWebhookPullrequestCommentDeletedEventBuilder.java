package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcommentdeleted;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequest;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequestComment;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepository;

@Generated
public final class BitbucketCloudWebhookPullrequestCommentDeletedEventBuilder {

    private BitbucketCloudWebhookAccount actor;
    private BitbucketCloudWebhookRepository repository;
    private BitbucketCloudWebhookPullrequest pullrequest;
    private BitbucketCloudWebhookPullrequestComment comment;

    private BitbucketCloudWebhookPullrequestCommentDeletedEventBuilder() {}

    public static BitbucketCloudWebhookPullrequestCommentDeletedEventBuilder builder() {
        return new BitbucketCloudWebhookPullrequestCommentDeletedEventBuilder();
    }

    public static BitbucketCloudWebhookPullrequestCommentDeletedEventBuilder builder(final BitbucketCloudWebhookPullrequestCommentDeletedEvent from) {
        return new BitbucketCloudWebhookPullrequestCommentDeletedEventBuilder()
                .actor(from.actor())
                .repository(from.repository())
                .pullrequest(from.pullrequest())
                .comment(from.comment());
    }

    public BitbucketCloudWebhookPullrequestCommentDeletedEventBuilder actor(final BitbucketCloudWebhookAccount actor) {
        this.actor = actor;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentDeletedEventBuilder repository(final BitbucketCloudWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentDeletedEventBuilder pullrequest(final BitbucketCloudWebhookPullrequest pullrequest) {
        this.pullrequest = pullrequest;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentDeletedEventBuilder comment(final BitbucketCloudWebhookPullrequestComment comment) {
        this.comment = comment;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentDeletedEvent build() {
        return new BitbucketCloudWebhookPullrequestCommentDeletedEvent(actor, repository, pullrequest, comment);
    }
}
