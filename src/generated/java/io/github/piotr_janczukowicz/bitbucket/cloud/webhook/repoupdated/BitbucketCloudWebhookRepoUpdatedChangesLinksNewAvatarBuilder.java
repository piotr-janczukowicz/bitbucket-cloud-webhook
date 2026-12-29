package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repoupdated;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoUpdatedChangesLinksNewAvatarBuilder {

    private String href;

    private BitbucketCloudWebhookRepoUpdatedChangesLinksNewAvatarBuilder() {}

    public static BitbucketCloudWebhookRepoUpdatedChangesLinksNewAvatarBuilder builder() {
        return new BitbucketCloudWebhookRepoUpdatedChangesLinksNewAvatarBuilder();
    }

    public static BitbucketCloudWebhookRepoUpdatedChangesLinksNewAvatarBuilder builder(final BitbucketCloudWebhookRepoUpdatedChangesLinksNewAvatar from) {
        return new BitbucketCloudWebhookRepoUpdatedChangesLinksNewAvatarBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookRepoUpdatedChangesLinksNewAvatarBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepoUpdatedChangesLinksNewAvatar build() {
        return new BitbucketCloudWebhookRepoUpdatedChangesLinksNewAvatar(href);
    }
}
