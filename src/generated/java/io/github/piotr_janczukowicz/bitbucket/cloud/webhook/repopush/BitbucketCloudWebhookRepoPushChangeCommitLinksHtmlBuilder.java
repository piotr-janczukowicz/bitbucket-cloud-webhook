package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeCommitLinksHtmlBuilder {

    private String href;

    private BitbucketCloudWebhookRepoPushChangeCommitLinksHtmlBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeCommitLinksHtmlBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeCommitLinksHtmlBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeCommitLinksHtmlBuilder builder(final BitbucketCloudWebhookRepoPushChangeCommitLinksHtml from) {
        return new BitbucketCloudWebhookRepoPushChangeCommitLinksHtmlBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoPushChangeCommitLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeCommitLinksHtml build() {
        return new BitbucketCloudWebhookRepoPushChangeCommitLinksHtml(href);
    }
}
