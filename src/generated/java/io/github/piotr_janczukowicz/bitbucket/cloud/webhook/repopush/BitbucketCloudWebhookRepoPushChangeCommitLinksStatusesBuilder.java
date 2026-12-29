package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeCommitLinksStatusesBuilder {

    private String href;

    private BitbucketCloudWebhookRepoPushChangeCommitLinksStatusesBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeCommitLinksStatusesBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeCommitLinksStatusesBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeCommitLinksStatusesBuilder builder(final BitbucketCloudWebhookRepoPushChangeCommitLinksStatuses from) {
        return new BitbucketCloudWebhookRepoPushChangeCommitLinksStatusesBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoPushChangeCommitLinksStatusesBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeCommitLinksStatuses build() {
        return new BitbucketCloudWebhookRepoPushChangeCommitLinksStatuses(href);
    }
}
