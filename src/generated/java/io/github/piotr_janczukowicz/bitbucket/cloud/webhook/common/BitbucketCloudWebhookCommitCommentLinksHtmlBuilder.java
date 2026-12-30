package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookCommitCommentLinksHtmlBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookCommitCommentLinksHtmlBuilder() {}

    public static BitbucketCloudWebhookCommitCommentLinksHtmlBuilder builder() {
        return new BitbucketCloudWebhookCommitCommentLinksHtmlBuilder();
    }

    public static BitbucketCloudWebhookCommitCommentLinksHtmlBuilder builder(final BitbucketCloudWebhookCommitCommentLinksHtml from) {
        return new BitbucketCloudWebhookCommitCommentLinksHtmlBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookCommitCommentLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookCommitCommentLinksHtmlBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookCommitCommentLinksHtml build() {
        return new BitbucketCloudWebhookCommitCommentLinksHtml(href, name);
    }
}
