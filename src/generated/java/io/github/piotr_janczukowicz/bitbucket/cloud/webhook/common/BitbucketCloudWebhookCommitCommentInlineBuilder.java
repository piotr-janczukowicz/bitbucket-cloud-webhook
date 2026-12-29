package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookCommitCommentInlineBuilder {

    private Integer from;
    private Integer to;
    private Integer startFrom;
    private Integer startTo;
    private String path;

    private BitbucketCloudWebhookCommitCommentInlineBuilder() {}

    public static BitbucketCloudWebhookCommitCommentInlineBuilder builder() {
        return new BitbucketCloudWebhookCommitCommentInlineBuilder();
    }

    public static BitbucketCloudWebhookCommitCommentInlineBuilder builder(final BitbucketCloudWebhookCommitCommentInline source) {
        return new BitbucketCloudWebhookCommitCommentInlineBuilder()
                .from(source.from())
                .to(source.to())
                .startFrom(source.startFrom())
                .startTo(source.startTo())
                .path(source.path());
    }

    public BitbucketCloudWebhookCommitCommentInlineBuilder from(final Integer from) {
        this.from = from;
        return this;
    }

    public BitbucketCloudWebhookCommitCommentInlineBuilder to(final Integer to) {
        this.to = to;
        return this;
    }

    public BitbucketCloudWebhookCommitCommentInlineBuilder startFrom(final Integer startFrom) {
        this.startFrom = startFrom;
        return this;
    }

    public BitbucketCloudWebhookCommitCommentInlineBuilder startTo(final Integer startTo) {
        this.startTo = startTo;
        return this;
    }

    public BitbucketCloudWebhookCommitCommentInlineBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public BitbucketCloudWebhookCommitCommentInline build() {
        return new BitbucketCloudWebhookCommitCommentInline(from, to, startFrom, startTo, path);
    }
}
