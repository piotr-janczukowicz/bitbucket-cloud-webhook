package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeCommitLinksBuilder {

    private BitbucketCloudWebhookRepoPushChangeCommitLinksSelf self;
    private BitbucketCloudWebhookRepoPushChangeCommitLinksHtml html;
    private BitbucketCloudWebhookRepoPushChangeCommitLinksDiff diff;
    private BitbucketCloudWebhookRepoPushChangeCommitLinksApprove approve;
    private BitbucketCloudWebhookRepoPushChangeCommitLinksComments comments;
    private BitbucketCloudWebhookRepoPushChangeCommitLinksStatuses statuses;
    private BitbucketCloudWebhookRepoPushChangeCommitLinksPatch patch;

    private BitbucketCloudWebhookRepoPushChangeCommitLinksBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeCommitLinksBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeCommitLinksBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeCommitLinksBuilder builder(final BitbucketCloudWebhookRepoPushChangeCommitLinks from) {
        return new BitbucketCloudWebhookRepoPushChangeCommitLinksBuilder()
                .self(from.self())
                .html(from.html())
                .diff(from.diff())
                .approve(from.approve())
                .comments(from.comments())
                .statuses(from.statuses())
                .patch(from.patch());
    }

    public BitbucketCloudWebhookRepoPushChangeCommitLinksBuilder self(final BitbucketCloudWebhookRepoPushChangeCommitLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeCommitLinksBuilder html(final BitbucketCloudWebhookRepoPushChangeCommitLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeCommitLinksBuilder diff(final BitbucketCloudWebhookRepoPushChangeCommitLinksDiff diff) {
        this.diff = diff;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeCommitLinksBuilder approve(final BitbucketCloudWebhookRepoPushChangeCommitLinksApprove approve) {
        this.approve = approve;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeCommitLinksBuilder comments(final BitbucketCloudWebhookRepoPushChangeCommitLinksComments comments) {
        this.comments = comments;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeCommitLinksBuilder statuses(final BitbucketCloudWebhookRepoPushChangeCommitLinksStatuses statuses) {
        this.statuses = statuses;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeCommitLinksBuilder patch(final BitbucketCloudWebhookRepoPushChangeCommitLinksPatch patch) {
        this.patch = patch;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeCommitLinks build() {
        return new BitbucketCloudWebhookRepoPushChangeCommitLinks(self, html, diff, approve, comments, statuses, patch);
    }
}
