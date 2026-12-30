package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repoupdated;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoUpdatedChangesLinksNewBuilder {

    private BitbucketCloudWebhookRepoUpdatedChangesLinksNewAvatar avatar;
    private BitbucketCloudWebhookRepoUpdatedChangesLinksNewSelf self;
    private BitbucketCloudWebhookRepoUpdatedChangesLinksNewHtml html;

    private BitbucketCloudWebhookRepoUpdatedChangesLinksNewBuilder() {}

    public static BitbucketCloudWebhookRepoUpdatedChangesLinksNewBuilder builder() {
        return new BitbucketCloudWebhookRepoUpdatedChangesLinksNewBuilder();
    }

    public static BitbucketCloudWebhookRepoUpdatedChangesLinksNewBuilder builder(final BitbucketCloudWebhookRepoUpdatedChangesLinksNew from) {
        return new BitbucketCloudWebhookRepoUpdatedChangesLinksNewBuilder()
                .avatar(from.avatar())
                .self(from.self())
                .html(from.html());
    }

    public BitbucketCloudWebhookRepoUpdatedChangesLinksNewBuilder avatar(final BitbucketCloudWebhookRepoUpdatedChangesLinksNewAvatar avatar) {
        this.avatar = avatar;
        return this;
    }

    public BitbucketCloudWebhookRepoUpdatedChangesLinksNewBuilder self(final BitbucketCloudWebhookRepoUpdatedChangesLinksNewSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketCloudWebhookRepoUpdatedChangesLinksNewBuilder html(final BitbucketCloudWebhookRepoUpdatedChangesLinksNewHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookRepoUpdatedChangesLinksNew build() {
        return new BitbucketCloudWebhookRepoUpdatedChangesLinksNew(avatar, self, html);
    }
}
