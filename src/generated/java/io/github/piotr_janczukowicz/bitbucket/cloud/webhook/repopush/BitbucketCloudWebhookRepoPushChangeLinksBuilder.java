package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeLinksBuilder {

    private BitbucketCloudWebhookRepoPushChangeLinksHtml html;
    private BitbucketCloudWebhookRepoPushChangeLinksDiff diff;
    private BitbucketCloudWebhookRepoPushChangeLinksCommits commits;

    private BitbucketCloudWebhookRepoPushChangeLinksBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeLinksBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeLinksBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeLinksBuilder builder(final BitbucketCloudWebhookRepoPushChangeLinks from) {
        return new BitbucketCloudWebhookRepoPushChangeLinksBuilder()
                .html(from.html())
                .diff(from.diff())
                .commits(from.commits());
    }

    public BitbucketCloudWebhookRepoPushChangeLinksBuilder html(final BitbucketCloudWebhookRepoPushChangeLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeLinksBuilder diff(final BitbucketCloudWebhookRepoPushChangeLinksDiff diff) {
        this.diff = diff;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeLinksBuilder commits(final BitbucketCloudWebhookRepoPushChangeLinksCommits commits) {
        this.commits = commits;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeLinks build() {
        return new BitbucketCloudWebhookRepoPushChangeLinks(html, diff, commits);
    }
}
