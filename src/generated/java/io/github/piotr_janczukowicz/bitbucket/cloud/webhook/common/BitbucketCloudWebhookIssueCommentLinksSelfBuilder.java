package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookIssueCommentLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookIssueCommentLinksSelfBuilder() {}

    public static BitbucketCloudWebhookIssueCommentLinksSelfBuilder builder() {
        return new BitbucketCloudWebhookIssueCommentLinksSelfBuilder();
    }

    public static BitbucketCloudWebhookIssueCommentLinksSelfBuilder builder(final BitbucketCloudWebhookIssueCommentLinksSelf from) {
        return new BitbucketCloudWebhookIssueCommentLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookIssueCommentLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookIssueCommentLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookIssueCommentLinksSelf build() {
        return new BitbucketCloudWebhookIssueCommentLinksSelf(href, name);
    }
}
