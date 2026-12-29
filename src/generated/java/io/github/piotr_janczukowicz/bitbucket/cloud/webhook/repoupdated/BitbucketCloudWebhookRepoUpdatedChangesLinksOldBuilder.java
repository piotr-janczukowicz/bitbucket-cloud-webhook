package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repoupdated;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoUpdatedChangesLinksOldBuilder {

    private BitbucketCloudWebhookRepoUpdatedChangesLinksOldAvatar avatar;
    private BitbucketCloudWebhookRepoUpdatedChangesLinksOldSelf self;
    private BitbucketCloudWebhookRepoUpdatedChangesLinksOldHtml html;

    private BitbucketCloudWebhookRepoUpdatedChangesLinksOldBuilder() {}

    public static BitbucketCloudWebhookRepoUpdatedChangesLinksOldBuilder builder() {
        return new BitbucketCloudWebhookRepoUpdatedChangesLinksOldBuilder();
    }

    public static BitbucketCloudWebhookRepoUpdatedChangesLinksOldBuilder builder(final BitbucketCloudWebhookRepoUpdatedChangesLinksOld from) {
        return new BitbucketCloudWebhookRepoUpdatedChangesLinksOldBuilder()
                .avatar(from.avatar())
                .self(from.self())
                .html(from.html());
    }

    public BitbucketCloudWebhookRepoUpdatedChangesLinksOldBuilder avatar(final BitbucketCloudWebhookRepoUpdatedChangesLinksOldAvatar avatar) {
        this.avatar = avatar;
        return this;
    }

    public BitbucketCloudWebhookRepoUpdatedChangesLinksOldBuilder self(final BitbucketCloudWebhookRepoUpdatedChangesLinksOldSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketCloudWebhookRepoUpdatedChangesLinksOldBuilder html(final BitbucketCloudWebhookRepoUpdatedChangesLinksOldHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookRepoUpdatedChangesLinksOld build() {
        return new BitbucketCloudWebhookRepoUpdatedChangesLinksOld(avatar, self, html);
    }
}
