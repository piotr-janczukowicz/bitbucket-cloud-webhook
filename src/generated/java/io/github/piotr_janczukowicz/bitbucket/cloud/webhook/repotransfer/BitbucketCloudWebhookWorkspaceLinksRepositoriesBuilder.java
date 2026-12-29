package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repotransfer;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookWorkspaceLinksRepositoriesBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookWorkspaceLinksRepositoriesBuilder() {}

    public static BitbucketCloudWebhookWorkspaceLinksRepositoriesBuilder builder() {
        return new BitbucketCloudWebhookWorkspaceLinksRepositoriesBuilder();
    }

    public static BitbucketCloudWebhookWorkspaceLinksRepositoriesBuilder builder(final BitbucketCloudWebhookWorkspaceLinksRepositories from) {
        return new BitbucketCloudWebhookWorkspaceLinksRepositoriesBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookWorkspaceLinksRepositoriesBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceLinksRepositoriesBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceLinksRepositories build() {
        return new BitbucketCloudWebhookWorkspaceLinksRepositories(href, name);
    }
}
