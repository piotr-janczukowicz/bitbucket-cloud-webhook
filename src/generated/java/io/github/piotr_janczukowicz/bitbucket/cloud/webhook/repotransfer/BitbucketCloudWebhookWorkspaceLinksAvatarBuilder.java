package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repotransfer;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookWorkspaceLinksAvatarBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookWorkspaceLinksAvatarBuilder() {}

    public static BitbucketCloudWebhookWorkspaceLinksAvatarBuilder builder() {
        return new BitbucketCloudWebhookWorkspaceLinksAvatarBuilder();
    }

    public static BitbucketCloudWebhookWorkspaceLinksAvatarBuilder builder(final BitbucketCloudWebhookWorkspaceLinksAvatar from) {
        return new BitbucketCloudWebhookWorkspaceLinksAvatarBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookWorkspaceLinksAvatarBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceLinksAvatarBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceLinksAvatar build() {
        return new BitbucketCloudWebhookWorkspaceLinksAvatar(href, name);
    }
}
