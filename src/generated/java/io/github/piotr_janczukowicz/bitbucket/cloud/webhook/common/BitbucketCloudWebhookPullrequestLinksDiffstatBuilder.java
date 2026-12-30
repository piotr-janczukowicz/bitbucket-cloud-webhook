package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestLinksDiffstatBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookPullrequestLinksDiffstatBuilder() {}

    public static BitbucketCloudWebhookPullrequestLinksDiffstatBuilder builder() {
        return new BitbucketCloudWebhookPullrequestLinksDiffstatBuilder();
    }

    public static BitbucketCloudWebhookPullrequestLinksDiffstatBuilder builder(final BitbucketCloudWebhookPullrequestLinksDiffstat from) {
        return new BitbucketCloudWebhookPullrequestLinksDiffstatBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookPullrequestLinksDiffstatBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksDiffstatBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksDiffstat build() {
        return new BitbucketCloudWebhookPullrequestLinksDiffstat(href, name);
    }
}
