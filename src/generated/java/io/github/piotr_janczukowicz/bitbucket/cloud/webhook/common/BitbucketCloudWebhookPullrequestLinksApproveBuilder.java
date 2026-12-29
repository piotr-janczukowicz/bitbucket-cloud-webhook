package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestLinksApproveBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookPullrequestLinksApproveBuilder() {}

    public static BitbucketCloudWebhookPullrequestLinksApproveBuilder builder() {
        return new BitbucketCloudWebhookPullrequestLinksApproveBuilder();
    }

    public static BitbucketCloudWebhookPullrequestLinksApproveBuilder builder(final BitbucketCloudWebhookPullrequestLinksApprove from) {
        return new BitbucketCloudWebhookPullrequestLinksApproveBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookPullrequestLinksApproveBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksApproveBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksApprove build() {
        return new BitbucketCloudWebhookPullrequestLinksApprove(href, name);
    }
}
