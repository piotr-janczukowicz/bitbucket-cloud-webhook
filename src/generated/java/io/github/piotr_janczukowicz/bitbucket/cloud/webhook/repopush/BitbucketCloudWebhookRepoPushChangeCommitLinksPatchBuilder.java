package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeCommitLinksPatchBuilder {

    private String href;

    private BitbucketCloudWebhookRepoPushChangeCommitLinksPatchBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeCommitLinksPatchBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeCommitLinksPatchBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeCommitLinksPatchBuilder builder(final BitbucketCloudWebhookRepoPushChangeCommitLinksPatch from) {
        return new BitbucketCloudWebhookRepoPushChangeCommitLinksPatchBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoPushChangeCommitLinksPatchBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeCommitLinksPatch build() {
        return new BitbucketCloudWebhookRepoPushChangeCommitLinksPatch(href);
    }
}
