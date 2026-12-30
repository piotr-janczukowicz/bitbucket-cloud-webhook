package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestLinksCommentsBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookPullrequestLinksCommentsBuilder() {}

    public static BitbucketCloudWebhookPullrequestLinksCommentsBuilder builder() {
        return new BitbucketCloudWebhookPullrequestLinksCommentsBuilder();
    }

    public static BitbucketCloudWebhookPullrequestLinksCommentsBuilder builder(final BitbucketCloudWebhookPullrequestLinksComments from) {
        return new BitbucketCloudWebhookPullrequestLinksCommentsBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookPullrequestLinksCommentsBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksCommentsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksComments build() {
        return new BitbucketCloudWebhookPullrequestLinksComments(href, name);
    }
}
