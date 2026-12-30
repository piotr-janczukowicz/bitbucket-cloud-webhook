package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repocommitcommentcreated;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookCommitComment;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepository;

@Generated
public final class BitbucketCloudWebhookRepoCommitCommentCreatedEventBuilder {

    private BitbucketCloudWebhookAccount actor;
    private BitbucketCloudWebhookCommitComment comment;
    private BitbucketCloudWebhookRepository repository;
    private BitbucketCloudWebhookRepoCommitCommentCreatedCommit commit;

    private BitbucketCloudWebhookRepoCommitCommentCreatedEventBuilder() {}

    public static BitbucketCloudWebhookRepoCommitCommentCreatedEventBuilder builder() {
        return new BitbucketCloudWebhookRepoCommitCommentCreatedEventBuilder();
    }

    public static BitbucketCloudWebhookRepoCommitCommentCreatedEventBuilder builder(final BitbucketCloudWebhookRepoCommitCommentCreatedEvent from) {
        return new BitbucketCloudWebhookRepoCommitCommentCreatedEventBuilder()
                .actor(from.actor())
                .comment(from.comment())
                .repository(from.repository())
                .commit(from.commit());
    }

    public BitbucketCloudWebhookRepoCommitCommentCreatedEventBuilder actor(final BitbucketCloudWebhookAccount actor) {
        this.actor = actor;
        return this;
    }

    public BitbucketCloudWebhookRepoCommitCommentCreatedEventBuilder comment(final BitbucketCloudWebhookCommitComment comment) {
        this.comment = comment;
        return this;
    }

    public BitbucketCloudWebhookRepoCommitCommentCreatedEventBuilder repository(final BitbucketCloudWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketCloudWebhookRepoCommitCommentCreatedEventBuilder commit(final BitbucketCloudWebhookRepoCommitCommentCreatedCommit commit) {
        this.commit = commit;
        return this;
    }

    public BitbucketCloudWebhookRepoCommitCommentCreatedEvent build() {
        return new BitbucketCloudWebhookRepoCommitCommentCreatedEvent(actor, comment, repository, commit);
    }
}
