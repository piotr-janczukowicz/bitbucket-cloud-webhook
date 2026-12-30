package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repoupdated;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoUpdatedChangesLinksOldAvatarBuilder {

    private String href;

    private BitbucketCloudWebhookRepoUpdatedChangesLinksOldAvatarBuilder() {}

    public static BitbucketCloudWebhookRepoUpdatedChangesLinksOldAvatarBuilder builder() {
        return new BitbucketCloudWebhookRepoUpdatedChangesLinksOldAvatarBuilder();
    }

    public static BitbucketCloudWebhookRepoUpdatedChangesLinksOldAvatarBuilder builder(final BitbucketCloudWebhookRepoUpdatedChangesLinksOldAvatar from) {
        return new BitbucketCloudWebhookRepoUpdatedChangesLinksOldAvatarBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoUpdatedChangesLinksOldAvatarBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoUpdatedChangesLinksOldAvatar build() {
        return new BitbucketCloudWebhookRepoUpdatedChangesLinksOldAvatar(href);
    }
}
