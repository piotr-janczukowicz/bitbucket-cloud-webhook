package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repoupdated;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoUpdatedChangesLinksOldHtmlBuilder {

    private String href;

    private BitbucketCloudWebhookRepoUpdatedChangesLinksOldHtmlBuilder() {}

    public static BitbucketCloudWebhookRepoUpdatedChangesLinksOldHtmlBuilder builder() {
        return new BitbucketCloudWebhookRepoUpdatedChangesLinksOldHtmlBuilder();
    }

    public static BitbucketCloudWebhookRepoUpdatedChangesLinksOldHtmlBuilder builder(final BitbucketCloudWebhookRepoUpdatedChangesLinksOldHtml from) {
        return new BitbucketCloudWebhookRepoUpdatedChangesLinksOldHtmlBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoUpdatedChangesLinksOldHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoUpdatedChangesLinksOldHtml build() {
        return new BitbucketCloudWebhookRepoUpdatedChangesLinksOldHtml(href);
    }
}
