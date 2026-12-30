package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookIssueLinksHtmlBuilder {

    private String href;

    private BitbucketCloudWebhookIssueLinksHtmlBuilder() {}

    public static BitbucketCloudWebhookIssueLinksHtmlBuilder builder() {
        return new BitbucketCloudWebhookIssueLinksHtmlBuilder();
    }

    public static BitbucketCloudWebhookIssueLinksHtmlBuilder builder(final BitbucketCloudWebhookIssueLinksHtml from) {
        return new BitbucketCloudWebhookIssueLinksHtmlBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookIssueLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookIssueLinksHtml build() {
        return new BitbucketCloudWebhookIssueLinksHtml(href);
    }
}
