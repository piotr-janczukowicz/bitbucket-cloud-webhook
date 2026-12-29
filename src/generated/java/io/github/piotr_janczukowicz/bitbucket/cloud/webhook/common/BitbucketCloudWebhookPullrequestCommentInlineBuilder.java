package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestCommentInlineBuilder {

    private Integer from;
    private Integer to;
    private Integer startFrom;
    private Integer startTo;
    private String path;

    private BitbucketCloudWebhookPullrequestCommentInlineBuilder() {}

    public static BitbucketCloudWebhookPullrequestCommentInlineBuilder builder() {
        return new BitbucketCloudWebhookPullrequestCommentInlineBuilder();
    }

    public static BitbucketCloudWebhookPullrequestCommentInlineBuilder builder(final BitbucketCloudWebhookPullrequestCommentInline source) {
        return new BitbucketCloudWebhookPullrequestCommentInlineBuilder()
                .from(source.from())
                .to(source.to())
                .startFrom(source.startFrom())
                .startTo(source.startTo())
                .path(source.path());
    }

    public BitbucketCloudWebhookPullrequestCommentInlineBuilder from(final Integer from) {
        this.from = from;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentInlineBuilder to(final Integer to) {
        this.to = to;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentInlineBuilder startFrom(final Integer startFrom) {
        this.startFrom = startFrom;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentInlineBuilder startTo(final Integer startTo) {
        this.startTo = startTo;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentInlineBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentInline build() {
        return new BitbucketCloudWebhookPullrequestCommentInline(from, to, startFrom, startTo, path);
    }
}
