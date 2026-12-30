package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookBranchLinksBuilder {

    private BitbucketCloudWebhookBranchLinksSelf self;
    private BitbucketCloudWebhookBranchLinksCommits commits;
    private BitbucketCloudWebhookBranchLinksHtml html;

    private BitbucketCloudWebhookBranchLinksBuilder() {}

    public static BitbucketCloudWebhookBranchLinksBuilder builder() {
        return new BitbucketCloudWebhookBranchLinksBuilder();
    }

    public static BitbucketCloudWebhookBranchLinksBuilder builder(final BitbucketCloudWebhookBranchLinks from) {
        return new BitbucketCloudWebhookBranchLinksBuilder()
                .self(from.self())
                .commits(from.commits())
                .html(from.html());
    }

    public BitbucketCloudWebhookBranchLinksBuilder self(final BitbucketCloudWebhookBranchLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketCloudWebhookBranchLinksBuilder commits(final BitbucketCloudWebhookBranchLinksCommits commits) {
        this.commits = commits;
        return this;
    }

    public BitbucketCloudWebhookBranchLinksBuilder html(final BitbucketCloudWebhookBranchLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookBranchLinks build() {
        return new BitbucketCloudWebhookBranchLinks(self, commits, html);
    }
}
