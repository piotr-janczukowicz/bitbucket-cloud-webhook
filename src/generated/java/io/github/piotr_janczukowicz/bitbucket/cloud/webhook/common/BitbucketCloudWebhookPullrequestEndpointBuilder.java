package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestEndpointBuilder {

    private BitbucketCloudWebhookRepository repository;
    private BitbucketCloudWebhookPullrequestEndpointBranch branch;
    private BitbucketCloudWebhookPullrequestEndpointCommit commit;

    private BitbucketCloudWebhookPullrequestEndpointBuilder() {}

    public static BitbucketCloudWebhookPullrequestEndpointBuilder builder() {
        return new BitbucketCloudWebhookPullrequestEndpointBuilder();
    }

    public static BitbucketCloudWebhookPullrequestEndpointBuilder builder(final BitbucketCloudWebhookPullrequestEndpoint from) {
        return new BitbucketCloudWebhookPullrequestEndpointBuilder()
                .repository(from.repository())
                .branch(from.branch())
                .commit(from.commit());
    }

    public BitbucketCloudWebhookPullrequestEndpointBuilder repository(final BitbucketCloudWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketCloudWebhookPullrequestEndpointBuilder branch(final BitbucketCloudWebhookPullrequestEndpointBranch branch) {
        this.branch = branch;
        return this;
    }

    public BitbucketCloudWebhookPullrequestEndpointBuilder commit(final BitbucketCloudWebhookPullrequestEndpointCommit commit) {
        this.commit = commit;
        return this;
    }

    public BitbucketCloudWebhookPullrequestEndpoint build() {
        return new BitbucketCloudWebhookPullrequestEndpoint(repository, branch, commit);
    }
}
