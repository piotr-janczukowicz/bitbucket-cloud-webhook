package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestMergeCommitLinksHtmlBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookPullrequestMergeCommitLinksHtmlBuilder() {}

    public static BitbucketCloudWebhookPullrequestMergeCommitLinksHtmlBuilder builder() {
        return new BitbucketCloudWebhookPullrequestMergeCommitLinksHtmlBuilder();
    }

    public static BitbucketCloudWebhookPullrequestMergeCommitLinksHtmlBuilder builder(final BitbucketCloudWebhookPullrequestMergeCommitLinksHtml from) {
        return new BitbucketCloudWebhookPullrequestMergeCommitLinksHtmlBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookPullrequestMergeCommitLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookPullrequestMergeCommitLinksHtmlBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookPullrequestMergeCommitLinksHtml build() {
        return new BitbucketCloudWebhookPullrequestMergeCommitLinksHtml(href, name);
    }
}
