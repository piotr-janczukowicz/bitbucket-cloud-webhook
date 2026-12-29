package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcommentreopened;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequest;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequestComment;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepository;

@Generated
public final class BitbucketCloudWebhookPullrequestCommentReopenedEventBuilder {

    private BitbucketCloudWebhookAccount actor;
    private BitbucketCloudWebhookRepository repository;
    private BitbucketCloudWebhookPullrequest pullrequest;
    private BitbucketCloudWebhookPullrequestComment comment;

    private BitbucketCloudWebhookPullrequestCommentReopenedEventBuilder() {}

    public static BitbucketCloudWebhookPullrequestCommentReopenedEventBuilder builder() {
        return new BitbucketCloudWebhookPullrequestCommentReopenedEventBuilder();
    }

    public static BitbucketCloudWebhookPullrequestCommentReopenedEventBuilder builder(final BitbucketCloudWebhookPullrequestCommentReopenedEvent from) {
        return new BitbucketCloudWebhookPullrequestCommentReopenedEventBuilder()
                .actor(from.actor())
                .repository(from.repository())
                .pullrequest(from.pullrequest())
                .comment(from.comment());
    }

    public BitbucketCloudWebhookPullrequestCommentReopenedEventBuilder actor(final BitbucketCloudWebhookAccount actor) {
        this.actor = actor;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentReopenedEventBuilder repository(final BitbucketCloudWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentReopenedEventBuilder pullrequest(final BitbucketCloudWebhookPullrequest pullrequest) {
        this.pullrequest = pullrequest;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentReopenedEventBuilder comment(final BitbucketCloudWebhookPullrequestComment comment) {
        this.comment = comment;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentReopenedEvent build() {
        return new BitbucketCloudWebhookPullrequestCommentReopenedEvent(actor, repository, pullrequest, comment);
    }
}
