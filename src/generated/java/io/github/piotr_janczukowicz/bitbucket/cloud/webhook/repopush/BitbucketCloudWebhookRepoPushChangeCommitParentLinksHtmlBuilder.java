package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeCommitParentLinksHtmlBuilder {

    private String href;

    private BitbucketCloudWebhookRepoPushChangeCommitParentLinksHtmlBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeCommitParentLinksHtmlBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeCommitParentLinksHtmlBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeCommitParentLinksHtmlBuilder builder(final BitbucketCloudWebhookRepoPushChangeCommitParentLinksHtml from) {
        return new BitbucketCloudWebhookRepoPushChangeCommitParentLinksHtmlBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoPushChangeCommitParentLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeCommitParentLinksHtml build() {
        return new BitbucketCloudWebhookRepoPushChangeCommitParentLinksHtml(href);
    }
}
