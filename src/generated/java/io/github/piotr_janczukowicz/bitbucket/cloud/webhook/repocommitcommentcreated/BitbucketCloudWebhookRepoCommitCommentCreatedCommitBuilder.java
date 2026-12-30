package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repocommitcommentcreated;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoCommitCommentCreatedCommitBuilder {

    private String hash;
    private String type;
    private String message;

    private BitbucketCloudWebhookRepoCommitCommentCreatedCommitBuilder() {}

    public static BitbucketCloudWebhookRepoCommitCommentCreatedCommitBuilder builder() {
        return new BitbucketCloudWebhookRepoCommitCommentCreatedCommitBuilder();
    }

    public static BitbucketCloudWebhookRepoCommitCommentCreatedCommitBuilder builder(final BitbucketCloudWebhookRepoCommitCommentCreatedCommit from) {
        return new BitbucketCloudWebhookRepoCommitCommentCreatedCommitBuilder()
                .hash(from.hash())
                .type(from.type())
                .message(from.message());
    }

    public BitbucketCloudWebhookRepoCommitCommentCreatedCommitBuilder hash(final String hash) {
        this.hash = hash;
        return this;
    }

    public BitbucketCloudWebhookRepoCommitCommentCreatedCommitBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookRepoCommitCommentCreatedCommitBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public BitbucketCloudWebhookRepoCommitCommentCreatedCommit build() {
        return new BitbucketCloudWebhookRepoCommitCommentCreatedCommit(hash, type, message);
    }
}
