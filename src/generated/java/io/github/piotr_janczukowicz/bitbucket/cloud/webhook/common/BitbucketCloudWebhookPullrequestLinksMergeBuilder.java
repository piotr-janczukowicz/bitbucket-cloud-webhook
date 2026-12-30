package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestLinksMergeBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookPullrequestLinksMergeBuilder() {}

    public static BitbucketCloudWebhookPullrequestLinksMergeBuilder builder() {
        return new BitbucketCloudWebhookPullrequestLinksMergeBuilder();
    }

    public static BitbucketCloudWebhookPullrequestLinksMergeBuilder builder(final BitbucketCloudWebhookPullrequestLinksMerge from) {
        return new BitbucketCloudWebhookPullrequestLinksMergeBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookPullrequestLinksMergeBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksMergeBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksMerge build() {
        return new BitbucketCloudWebhookPullrequestLinksMerge(href, name);
    }
}
