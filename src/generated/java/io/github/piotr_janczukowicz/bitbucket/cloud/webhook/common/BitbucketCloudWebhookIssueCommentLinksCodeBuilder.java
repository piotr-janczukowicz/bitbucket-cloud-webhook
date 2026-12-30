package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookIssueCommentLinksCodeBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookIssueCommentLinksCodeBuilder() {}

    public static BitbucketCloudWebhookIssueCommentLinksCodeBuilder builder() {
        return new BitbucketCloudWebhookIssueCommentLinksCodeBuilder();
    }

    public static BitbucketCloudWebhookIssueCommentLinksCodeBuilder builder(final BitbucketCloudWebhookIssueCommentLinksCode from) {
        return new BitbucketCloudWebhookIssueCommentLinksCodeBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookIssueCommentLinksCodeBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookIssueCommentLinksCodeBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookIssueCommentLinksCode build() {
        return new BitbucketCloudWebhookIssueCommentLinksCode(href, name);
    }
}
