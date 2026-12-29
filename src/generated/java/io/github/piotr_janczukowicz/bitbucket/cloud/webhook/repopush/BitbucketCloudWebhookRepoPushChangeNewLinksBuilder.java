package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeNewLinksBuilder {

    private BitbucketCloudWebhookRepoPushChangeNewLinksSelf self;
    private BitbucketCloudWebhookRepoPushChangeNewLinksCommits commits;
    private BitbucketCloudWebhookRepoPushChangeNewLinksHtml html;
    private BitbucketCloudWebhookRepoPushChangeNewLinksPullrequestCreate pullrequestCreate;

    private BitbucketCloudWebhookRepoPushChangeNewLinksBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeNewLinksBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeNewLinksBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeNewLinksBuilder builder(final BitbucketCloudWebhookRepoPushChangeNewLinks from) {
        return new BitbucketCloudWebhookRepoPushChangeNewLinksBuilder()
                .self(from.self())
                .commits(from.commits())
                .html(from.html())
                .pullrequestCreate(from.pullrequestCreate());
    }

    public BitbucketCloudWebhookRepoPushChangeNewLinksBuilder self(final BitbucketCloudWebhookRepoPushChangeNewLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewLinksBuilder commits(final BitbucketCloudWebhookRepoPushChangeNewLinksCommits commits) {
        this.commits = commits;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewLinksBuilder html(final BitbucketCloudWebhookRepoPushChangeNewLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewLinksBuilder pullrequestCreate(final BitbucketCloudWebhookRepoPushChangeNewLinksPullrequestCreate pullrequestCreate) {
        this.pullrequestCreate = pullrequestCreate;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewLinks build() {
        return new BitbucketCloudWebhookRepoPushChangeNewLinks(self, commits, html, pullrequestCreate);
    }
}
