package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestLinksMergeabilityChecksBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookPullrequestLinksMergeabilityChecksBuilder() {}

    public static BitbucketCloudWebhookPullrequestLinksMergeabilityChecksBuilder builder() {
        return new BitbucketCloudWebhookPullrequestLinksMergeabilityChecksBuilder();
    }

    public static BitbucketCloudWebhookPullrequestLinksMergeabilityChecksBuilder builder(final BitbucketCloudWebhookPullrequestLinksMergeabilityChecks from) {
        return new BitbucketCloudWebhookPullrequestLinksMergeabilityChecksBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookPullrequestLinksMergeabilityChecksBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksMergeabilityChecksBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksMergeabilityChecks build() {
        return new BitbucketCloudWebhookPullrequestLinksMergeabilityChecks(href, name);
    }
}
