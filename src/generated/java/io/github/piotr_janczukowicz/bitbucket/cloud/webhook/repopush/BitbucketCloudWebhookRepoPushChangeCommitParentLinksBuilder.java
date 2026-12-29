package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeCommitParentLinksBuilder {

    private BitbucketCloudWebhookRepoPushChangeCommitParentLinksSelf self;
    private BitbucketCloudWebhookRepoPushChangeCommitParentLinksHtml html;

    private BitbucketCloudWebhookRepoPushChangeCommitParentLinksBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeCommitParentLinksBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeCommitParentLinksBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeCommitParentLinksBuilder builder(final BitbucketCloudWebhookRepoPushChangeCommitParentLinks from) {
        return new BitbucketCloudWebhookRepoPushChangeCommitParentLinksBuilder()
                .self(from.self())
                .html(from.html());
    }

    public BitbucketCloudWebhookRepoPushChangeCommitParentLinksBuilder self(final BitbucketCloudWebhookRepoPushChangeCommitParentLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeCommitParentLinksBuilder html(final BitbucketCloudWebhookRepoPushChangeCommitParentLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeCommitParentLinks build() {
        return new BitbucketCloudWebhookRepoPushChangeCommitParentLinks(self, html);
    }
}
