package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestLinksDeclineBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookPullrequestLinksDeclineBuilder() {}

    public static BitbucketCloudWebhookPullrequestLinksDeclineBuilder builder() {
        return new BitbucketCloudWebhookPullrequestLinksDeclineBuilder();
    }

    public static BitbucketCloudWebhookPullrequestLinksDeclineBuilder builder(final BitbucketCloudWebhookPullrequestLinksDecline from) {
        return new BitbucketCloudWebhookPullrequestLinksDeclineBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookPullrequestLinksDeclineBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksDeclineBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksDecline build() {
        return new BitbucketCloudWebhookPullrequestLinksDecline(href, name);
    }
}
