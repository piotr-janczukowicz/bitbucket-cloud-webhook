package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcommentresolved;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequest;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequestComment;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepository;

@Generated
public final class BitbucketCloudWebhookPullrequestCommentResolvedEventBuilder {

    private BitbucketCloudWebhookAccount actor;
    private BitbucketCloudWebhookRepository repository;
    private BitbucketCloudWebhookPullrequest pullrequest;
    private BitbucketCloudWebhookPullrequestComment comment;

    private BitbucketCloudWebhookPullrequestCommentResolvedEventBuilder() {}

    public static BitbucketCloudWebhookPullrequestCommentResolvedEventBuilder builder() {
        return new BitbucketCloudWebhookPullrequestCommentResolvedEventBuilder();
    }

    public static BitbucketCloudWebhookPullrequestCommentResolvedEventBuilder builder(final BitbucketCloudWebhookPullrequestCommentResolvedEvent from) {
        return new BitbucketCloudWebhookPullrequestCommentResolvedEventBuilder()
                .actor(from.actor())
                .repository(from.repository())
                .pullrequest(from.pullrequest())
                .comment(from.comment());
    }

    public BitbucketCloudWebhookPullrequestCommentResolvedEventBuilder actor(final BitbucketCloudWebhookAccount actor) {
        this.actor = actor;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentResolvedEventBuilder repository(final BitbucketCloudWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentResolvedEventBuilder pullrequest(final BitbucketCloudWebhookPullrequest pullrequest) {
        this.pullrequest = pullrequest;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentResolvedEventBuilder comment(final BitbucketCloudWebhookPullrequestComment comment) {
        this.comment = comment;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentResolvedEvent build() {
        return new BitbucketCloudWebhookPullrequestCommentResolvedEvent(actor, repository, pullrequest, comment);
    }
}
