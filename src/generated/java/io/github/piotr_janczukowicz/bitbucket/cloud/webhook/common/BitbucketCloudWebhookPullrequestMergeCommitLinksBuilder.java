package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestMergeCommitLinksBuilder {

    private BitbucketCloudWebhookPullrequestMergeCommitLinksSelf self;
    private BitbucketCloudWebhookPullrequestMergeCommitLinksHtml html;

    private BitbucketCloudWebhookPullrequestMergeCommitLinksBuilder() {}

    public static BitbucketCloudWebhookPullrequestMergeCommitLinksBuilder builder() {
        return new BitbucketCloudWebhookPullrequestMergeCommitLinksBuilder();
    }

    public static BitbucketCloudWebhookPullrequestMergeCommitLinksBuilder builder(final BitbucketCloudWebhookPullrequestMergeCommitLinks from) {
        return new BitbucketCloudWebhookPullrequestMergeCommitLinksBuilder()
                .self(from.self())
                .html(from.html());
    }

    public BitbucketCloudWebhookPullrequestMergeCommitLinksBuilder self(final BitbucketCloudWebhookPullrequestMergeCommitLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketCloudWebhookPullrequestMergeCommitLinksBuilder html(final BitbucketCloudWebhookPullrequestMergeCommitLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookPullrequestMergeCommitLinks build() {
        return new BitbucketCloudWebhookPullrequestMergeCommitLinks(self, html);
    }
}
