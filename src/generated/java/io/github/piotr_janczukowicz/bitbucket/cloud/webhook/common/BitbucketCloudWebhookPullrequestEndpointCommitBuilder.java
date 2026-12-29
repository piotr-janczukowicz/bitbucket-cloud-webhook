package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestEndpointCommitBuilder {

    private String hash;
    private String type;
    private BitbucketCloudWebhookPullrequestEndpointCommitLinks links;

    private BitbucketCloudWebhookPullrequestEndpointCommitBuilder() {}

    public static BitbucketCloudWebhookPullrequestEndpointCommitBuilder builder() {
        return new BitbucketCloudWebhookPullrequestEndpointCommitBuilder();
    }

    public static BitbucketCloudWebhookPullrequestEndpointCommitBuilder builder(final BitbucketCloudWebhookPullrequestEndpointCommit from) {
        return new BitbucketCloudWebhookPullrequestEndpointCommitBuilder()
                .hash(from.hash())
                .type(from.type())
                .links(from.links());
    }

    public BitbucketCloudWebhookPullrequestEndpointCommitBuilder hash(final String hash) {
        this.hash = hash;
        return this;
    }

    public BitbucketCloudWebhookPullrequestEndpointCommitBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookPullrequestEndpointCommitBuilder links(final BitbucketCloudWebhookPullrequestEndpointCommitLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCloudWebhookPullrequestEndpointCommit build() {
        return new BitbucketCloudWebhookPullrequestEndpointCommit(hash, type, links);
    }
}
