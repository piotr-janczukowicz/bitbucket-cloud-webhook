package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookPullrequestLinksSelfBuilder() {}

    public static BitbucketCloudWebhookPullrequestLinksSelfBuilder builder() {
        return new BitbucketCloudWebhookPullrequestLinksSelfBuilder();
    }

    public static BitbucketCloudWebhookPullrequestLinksSelfBuilder builder(final BitbucketCloudWebhookPullrequestLinksSelf from) {
        return new BitbucketCloudWebhookPullrequestLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookPullrequestLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksSelf build() {
        return new BitbucketCloudWebhookPullrequestLinksSelf(href, name);
    }
}
