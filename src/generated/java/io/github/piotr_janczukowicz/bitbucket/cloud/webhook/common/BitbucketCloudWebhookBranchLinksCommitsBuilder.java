package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookBranchLinksCommitsBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookBranchLinksCommitsBuilder() {}

    public static BitbucketCloudWebhookBranchLinksCommitsBuilder builder() {
        return new BitbucketCloudWebhookBranchLinksCommitsBuilder();
    }

    public static BitbucketCloudWebhookBranchLinksCommitsBuilder builder(final BitbucketCloudWebhookBranchLinksCommits from) {
        return new BitbucketCloudWebhookBranchLinksCommitsBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookBranchLinksCommitsBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookBranchLinksCommitsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookBranchLinksCommits build() {
        return new BitbucketCloudWebhookBranchLinksCommits(href, name);
    }
}
