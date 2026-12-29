package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestMergeCommitLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookPullrequestMergeCommitLinksSelfBuilder() {}

    public static BitbucketCloudWebhookPullrequestMergeCommitLinksSelfBuilder builder() {
        return new BitbucketCloudWebhookPullrequestMergeCommitLinksSelfBuilder();
    }

    public static BitbucketCloudWebhookPullrequestMergeCommitLinksSelfBuilder builder(final BitbucketCloudWebhookPullrequestMergeCommitLinksSelf from) {
        return new BitbucketCloudWebhookPullrequestMergeCommitLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookPullrequestMergeCommitLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookPullrequestMergeCommitLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookPullrequestMergeCommitLinksSelf build() {
        return new BitbucketCloudWebhookPullrequestMergeCommitLinksSelf(href, name);
    }
}
