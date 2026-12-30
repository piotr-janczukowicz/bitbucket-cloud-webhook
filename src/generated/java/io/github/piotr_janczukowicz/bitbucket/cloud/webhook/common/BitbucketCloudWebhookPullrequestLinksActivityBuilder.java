package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestLinksActivityBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookPullrequestLinksActivityBuilder() {}

    public static BitbucketCloudWebhookPullrequestLinksActivityBuilder builder() {
        return new BitbucketCloudWebhookPullrequestLinksActivityBuilder();
    }

    public static BitbucketCloudWebhookPullrequestLinksActivityBuilder builder(final BitbucketCloudWebhookPullrequestLinksActivity from) {
        return new BitbucketCloudWebhookPullrequestLinksActivityBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookPullrequestLinksActivityBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksActivityBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksActivity build() {
        return new BitbucketCloudWebhookPullrequestLinksActivity(href, name);
    }
}
