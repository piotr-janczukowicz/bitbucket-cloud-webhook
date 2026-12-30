package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestLinksBuilder {

    private BitbucketCloudWebhookPullrequestLinksSelf self;
    private BitbucketCloudWebhookPullrequestLinksHtml html;
    private BitbucketCloudWebhookPullrequestLinksCommits commits;
    private BitbucketCloudWebhookPullrequestLinksApprove approve;
    private BitbucketCloudWebhookPullrequestLinksDiff diff;
    private BitbucketCloudWebhookPullrequestLinksDiffstat diffstat;
    private BitbucketCloudWebhookPullrequestLinksComments comments;
    private BitbucketCloudWebhookPullrequestLinksActivity activity;
    private BitbucketCloudWebhookPullrequestLinksMerge merge;
    private BitbucketCloudWebhookPullrequestLinksDecline decline;
    private BitbucketCloudWebhookPullrequestLinksMergeabilityChecks mergeabilityChecks;
    private BitbucketCloudWebhookPullrequestLinksRequestChanges requestChanges;
    private BitbucketCloudWebhookPullrequestLinksStatuses statuses;

    private BitbucketCloudWebhookPullrequestLinksBuilder() {}

    public static BitbucketCloudWebhookPullrequestLinksBuilder builder() {
        return new BitbucketCloudWebhookPullrequestLinksBuilder();
    }

    public static BitbucketCloudWebhookPullrequestLinksBuilder builder(final BitbucketCloudWebhookPullrequestLinks from) {
        return new BitbucketCloudWebhookPullrequestLinksBuilder()
                .self(from.self())
                .html(from.html())
                .commits(from.commits())
                .approve(from.approve())
                .diff(from.diff())
                .diffstat(from.diffstat())
                .comments(from.comments())
                .activity(from.activity())
                .merge(from.merge())
                .decline(from.decline())
                .mergeabilityChecks(from.mergeabilityChecks())
                .requestChanges(from.requestChanges())
                .statuses(from.statuses());
    }

    public BitbucketCloudWebhookPullrequestLinksBuilder self(final BitbucketCloudWebhookPullrequestLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksBuilder html(final BitbucketCloudWebhookPullrequestLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksBuilder commits(final BitbucketCloudWebhookPullrequestLinksCommits commits) {
        this.commits = commits;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksBuilder approve(final BitbucketCloudWebhookPullrequestLinksApprove approve) {
        this.approve = approve;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksBuilder diff(final BitbucketCloudWebhookPullrequestLinksDiff diff) {
        this.diff = diff;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksBuilder diffstat(final BitbucketCloudWebhookPullrequestLinksDiffstat diffstat) {
        this.diffstat = diffstat;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksBuilder comments(final BitbucketCloudWebhookPullrequestLinksComments comments) {
        this.comments = comments;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksBuilder activity(final BitbucketCloudWebhookPullrequestLinksActivity activity) {
        this.activity = activity;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksBuilder merge(final BitbucketCloudWebhookPullrequestLinksMerge merge) {
        this.merge = merge;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksBuilder decline(final BitbucketCloudWebhookPullrequestLinksDecline decline) {
        this.decline = decline;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksBuilder mergeabilityChecks(final BitbucketCloudWebhookPullrequestLinksMergeabilityChecks mergeabilityChecks) {
        this.mergeabilityChecks = mergeabilityChecks;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksBuilder requestChanges(final BitbucketCloudWebhookPullrequestLinksRequestChanges requestChanges) {
        this.requestChanges = requestChanges;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksBuilder statuses(final BitbucketCloudWebhookPullrequestLinksStatuses statuses) {
        this.statuses = statuses;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinks build() {
        return new BitbucketCloudWebhookPullrequestLinks(self, html, commits, approve, diff, diffstat, comments, activity, merge, decline, mergeabilityChecks, requestChanges, statuses);
    }
}
