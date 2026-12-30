package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookIssueLinksBuilder {

    private BitbucketCloudWebhookIssueLinksSelf self;
    private BitbucketCloudWebhookIssueLinksHtml html;

    private BitbucketCloudWebhookIssueLinksBuilder() {}

    public static BitbucketCloudWebhookIssueLinksBuilder builder() {
        return new BitbucketCloudWebhookIssueLinksBuilder();
    }

    public static BitbucketCloudWebhookIssueLinksBuilder builder(final BitbucketCloudWebhookIssueLinks from) {
        return new BitbucketCloudWebhookIssueLinksBuilder()
                .self(from.self())
                .html(from.html());
    }

    public BitbucketCloudWebhookIssueLinksBuilder self(final BitbucketCloudWebhookIssueLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketCloudWebhookIssueLinksBuilder html(final BitbucketCloudWebhookIssueLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookIssueLinks build() {
        return new BitbucketCloudWebhookIssueLinks(self, html);
    }
}
