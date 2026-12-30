package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repoupdated;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoUpdatedChangesLinksNewHtmlBuilder {

    private String href;

    private BitbucketCloudWebhookRepoUpdatedChangesLinksNewHtmlBuilder() {}

    public static BitbucketCloudWebhookRepoUpdatedChangesLinksNewHtmlBuilder builder() {
        return new BitbucketCloudWebhookRepoUpdatedChangesLinksNewHtmlBuilder();
    }

    public static BitbucketCloudWebhookRepoUpdatedChangesLinksNewHtmlBuilder builder(final BitbucketCloudWebhookRepoUpdatedChangesLinksNewHtml from) {
        return new BitbucketCloudWebhookRepoUpdatedChangesLinksNewHtmlBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoUpdatedChangesLinksNewHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoUpdatedChangesLinksNewHtml build() {
        return new BitbucketCloudWebhookRepoUpdatedChangesLinksNewHtml(href);
    }
}
