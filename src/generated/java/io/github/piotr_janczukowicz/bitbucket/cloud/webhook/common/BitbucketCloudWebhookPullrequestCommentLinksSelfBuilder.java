package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestCommentLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookPullrequestCommentLinksSelfBuilder() {}

    public static BitbucketCloudWebhookPullrequestCommentLinksSelfBuilder builder() {
        return new BitbucketCloudWebhookPullrequestCommentLinksSelfBuilder();
    }

    public static BitbucketCloudWebhookPullrequestCommentLinksSelfBuilder builder(final BitbucketCloudWebhookPullrequestCommentLinksSelf from) {
        return new BitbucketCloudWebhookPullrequestCommentLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookPullrequestCommentLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentLinksSelf build() {
        return new BitbucketCloudWebhookPullrequestCommentLinksSelf(href, name);
    }
}
