package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestEndpointCommitLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookPullrequestEndpointCommitLinksSelfBuilder() {}

    public static BitbucketCloudWebhookPullrequestEndpointCommitLinksSelfBuilder builder() {
        return new BitbucketCloudWebhookPullrequestEndpointCommitLinksSelfBuilder();
    }

    public static BitbucketCloudWebhookPullrequestEndpointCommitLinksSelfBuilder builder(final BitbucketCloudWebhookPullrequestEndpointCommitLinksSelf from) {
        return new BitbucketCloudWebhookPullrequestEndpointCommitLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookPullrequestEndpointCommitLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookPullrequestEndpointCommitLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookPullrequestEndpointCommitLinksSelf build() {
        return new BitbucketCloudWebhookPullrequestEndpointCommitLinksSelf(href, name);
    }
}
