package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repoupdated;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoUpdatedChangesLinksNewSelfBuilder {

    private String href;

    private BitbucketCloudWebhookRepoUpdatedChangesLinksNewSelfBuilder() {}

    public static BitbucketCloudWebhookRepoUpdatedChangesLinksNewSelfBuilder builder() {
        return new BitbucketCloudWebhookRepoUpdatedChangesLinksNewSelfBuilder();
    }

    public static BitbucketCloudWebhookRepoUpdatedChangesLinksNewSelfBuilder builder(final BitbucketCloudWebhookRepoUpdatedChangesLinksNewSelf from) {
        return new BitbucketCloudWebhookRepoUpdatedChangesLinksNewSelfBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoUpdatedChangesLinksNewSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoUpdatedChangesLinksNewSelf build() {
        return new BitbucketCloudWebhookRepoUpdatedChangesLinksNewSelf(href);
    }
}
