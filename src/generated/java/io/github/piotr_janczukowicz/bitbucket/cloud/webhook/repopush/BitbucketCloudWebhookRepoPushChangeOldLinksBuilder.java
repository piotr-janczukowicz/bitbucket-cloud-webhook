package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeOldLinksBuilder {

    private BitbucketCloudWebhookRepoPushChangeOldLinksSelf self;
    private BitbucketCloudWebhookRepoPushChangeOldLinksCommits commits;
    private BitbucketCloudWebhookRepoPushChangeOldLinksHtml html;
    private BitbucketCloudWebhookRepoPushChangeOldLinksPullrequestCreate pullrequestCreate;

    private BitbucketCloudWebhookRepoPushChangeOldLinksBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeOldLinksBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeOldLinksBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeOldLinksBuilder builder(final BitbucketCloudWebhookRepoPushChangeOldLinks from) {
        return new BitbucketCloudWebhookRepoPushChangeOldLinksBuilder()
                .self(from.self())
                .commits(from.commits())
                .html(from.html())
                .pullrequestCreate(from.pullrequestCreate());
    }

    public BitbucketCloudWebhookRepoPushChangeOldLinksBuilder self(final BitbucketCloudWebhookRepoPushChangeOldLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldLinksBuilder commits(final BitbucketCloudWebhookRepoPushChangeOldLinksCommits commits) {
        this.commits = commits;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldLinksBuilder html(final BitbucketCloudWebhookRepoPushChangeOldLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldLinksBuilder pullrequestCreate(final BitbucketCloudWebhookRepoPushChangeOldLinksPullrequestCreate pullrequestCreate) {
        this.pullrequestCreate = pullrequestCreate;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldLinks build() {
        return new BitbucketCloudWebhookRepoPushChangeOldLinks(self, commits, html, pullrequestCreate);
    }
}
