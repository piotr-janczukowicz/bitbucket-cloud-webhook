package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookIssueCommentInlineBuilder {

    private Integer from;
    private Integer to;
    private Integer startFrom;
    private Integer startTo;
    private String path;

    private BitbucketCloudWebhookIssueCommentInlineBuilder() {}

    public static BitbucketCloudWebhookIssueCommentInlineBuilder builder() {
        return new BitbucketCloudWebhookIssueCommentInlineBuilder();
    }

    public static BitbucketCloudWebhookIssueCommentInlineBuilder builder(final BitbucketCloudWebhookIssueCommentInline source) {
        return new BitbucketCloudWebhookIssueCommentInlineBuilder()
                .from(source.from())
                .to(source.to())
                .startFrom(source.startFrom())
                .startTo(source.startTo())
                .path(source.path());
    }

    public BitbucketCloudWebhookIssueCommentInlineBuilder from(final Integer from) {
        this.from = from;
        return this;
    }

    public BitbucketCloudWebhookIssueCommentInlineBuilder to(final Integer to) {
        this.to = to;
        return this;
    }

    public BitbucketCloudWebhookIssueCommentInlineBuilder startFrom(final Integer startFrom) {
        this.startFrom = startFrom;
        return this;
    }

    public BitbucketCloudWebhookIssueCommentInlineBuilder startTo(final Integer startTo) {
        this.startTo = startTo;
        return this;
    }

    public BitbucketCloudWebhookIssueCommentInlineBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public BitbucketCloudWebhookIssueCommentInline build() {
        return new BitbucketCloudWebhookIssueCommentInline(from, to, startFrom, startTo, path);
    }
}
