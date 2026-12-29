package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repotransfer;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookWorkspaceLinksMembersBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookWorkspaceLinksMembersBuilder() {}

    public static BitbucketCloudWebhookWorkspaceLinksMembersBuilder builder() {
        return new BitbucketCloudWebhookWorkspaceLinksMembersBuilder();
    }

    public static BitbucketCloudWebhookWorkspaceLinksMembersBuilder builder(final BitbucketCloudWebhookWorkspaceLinksMembers from) {
        return new BitbucketCloudWebhookWorkspaceLinksMembersBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookWorkspaceLinksMembersBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceLinksMembersBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceLinksMembers build() {
        return new BitbucketCloudWebhookWorkspaceLinksMembers(href, name);
    }
}
