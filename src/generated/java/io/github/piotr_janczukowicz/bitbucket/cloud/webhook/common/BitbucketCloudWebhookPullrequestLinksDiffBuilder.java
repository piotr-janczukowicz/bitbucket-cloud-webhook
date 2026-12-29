package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestLinksDiffBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookPullrequestLinksDiffBuilder() {}

    public static BitbucketCloudWebhookPullrequestLinksDiffBuilder builder() {
        return new BitbucketCloudWebhookPullrequestLinksDiffBuilder();
    }

    public static BitbucketCloudWebhookPullrequestLinksDiffBuilder builder(final BitbucketCloudWebhookPullrequestLinksDiff from) {
        return new BitbucketCloudWebhookPullrequestLinksDiffBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookPullrequestLinksDiffBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksDiffBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksDiff build() {
        return new BitbucketCloudWebhookPullrequestLinksDiff(href, name);
    }
}
