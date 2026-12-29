package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repotransfer;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookWorkspaceLinksOwnersBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookWorkspaceLinksOwnersBuilder() {}

    public static BitbucketCloudWebhookWorkspaceLinksOwnersBuilder builder() {
        return new BitbucketCloudWebhookWorkspaceLinksOwnersBuilder();
    }

    public static BitbucketCloudWebhookWorkspaceLinksOwnersBuilder builder(final BitbucketCloudWebhookWorkspaceLinksOwners from) {
        return new BitbucketCloudWebhookWorkspaceLinksOwnersBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookWorkspaceLinksOwnersBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceLinksOwnersBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceLinksOwners build() {
        return new BitbucketCloudWebhookWorkspaceLinksOwners(href, name);
    }
}
