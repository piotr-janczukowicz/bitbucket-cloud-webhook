package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestCommentLinksHtmlBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookPullrequestCommentLinksHtmlBuilder() {}

    public static BitbucketCloudWebhookPullrequestCommentLinksHtmlBuilder builder() {
        return new BitbucketCloudWebhookPullrequestCommentLinksHtmlBuilder();
    }

    public static BitbucketCloudWebhookPullrequestCommentLinksHtmlBuilder builder(final BitbucketCloudWebhookPullrequestCommentLinksHtml from) {
        return new BitbucketCloudWebhookPullrequestCommentLinksHtmlBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookPullrequestCommentLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentLinksHtmlBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentLinksHtml build() {
        return new BitbucketCloudWebhookPullrequestCommentLinksHtml(href, name);
    }
}
