package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepositoryLinksBranchesBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookRepositoryLinksBranchesBuilder() {}

    public static BitbucketCloudWebhookRepositoryLinksBranchesBuilder builder() {
        return new BitbucketCloudWebhookRepositoryLinksBranchesBuilder();
    }

    public static BitbucketCloudWebhookRepositoryLinksBranchesBuilder builder(final BitbucketCloudWebhookRepositoryLinksBranches from) {
        return new BitbucketCloudWebhookRepositoryLinksBranchesBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookRepositoryLinksBranchesBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksBranchesBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksBranches build() {
        return new BitbucketCloudWebhookRepositoryLinksBranches(href, name);
    }
}
