package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestMergeCommitBuilder {

    private String hash;
    private String type;
    private BitbucketCloudWebhookPullrequestMergeCommitLinks links;

    private BitbucketCloudWebhookPullrequestMergeCommitBuilder() {}

    public static BitbucketCloudWebhookPullrequestMergeCommitBuilder builder() {
        return new BitbucketCloudWebhookPullrequestMergeCommitBuilder();
    }

    public static BitbucketCloudWebhookPullrequestMergeCommitBuilder builder(final BitbucketCloudWebhookPullrequestMergeCommit from) {
        return new BitbucketCloudWebhookPullrequestMergeCommitBuilder()
                .hash(from.hash())
                .type(from.type())
                .links(from.links());
    }

    public BitbucketCloudWebhookPullrequestMergeCommitBuilder hash(final String hash) {
        this.hash = hash;
        return this;
    }

    public BitbucketCloudWebhookPullrequestMergeCommitBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookPullrequestMergeCommitBuilder links(final BitbucketCloudWebhookPullrequestMergeCommitLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCloudWebhookPullrequestMergeCommit build() {
        return new BitbucketCloudWebhookPullrequestMergeCommit(hash, type, links);
    }
}
