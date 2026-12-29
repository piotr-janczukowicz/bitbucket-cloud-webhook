package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestCommentLinksCodeBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookPullrequestCommentLinksCodeBuilder() {}

    public static BitbucketCloudWebhookPullrequestCommentLinksCodeBuilder builder() {
        return new BitbucketCloudWebhookPullrequestCommentLinksCodeBuilder();
    }

    public static BitbucketCloudWebhookPullrequestCommentLinksCodeBuilder builder(final BitbucketCloudWebhookPullrequestCommentLinksCode from) {
        return new BitbucketCloudWebhookPullrequestCommentLinksCodeBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookPullrequestCommentLinksCodeBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentLinksCodeBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentLinksCode build() {
        return new BitbucketCloudWebhookPullrequestCommentLinksCode(href, name);
    }
}
