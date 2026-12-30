package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repotransfer;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookWorkspaceLinksProjectsBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookWorkspaceLinksProjectsBuilder() {}

    public static BitbucketCloudWebhookWorkspaceLinksProjectsBuilder builder() {
        return new BitbucketCloudWebhookWorkspaceLinksProjectsBuilder();
    }

    public static BitbucketCloudWebhookWorkspaceLinksProjectsBuilder builder(final BitbucketCloudWebhookWorkspaceLinksProjects from) {
        return new BitbucketCloudWebhookWorkspaceLinksProjectsBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookWorkspaceLinksProjectsBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceLinksProjectsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceLinksProjects build() {
        return new BitbucketCloudWebhookWorkspaceLinksProjects(href, name);
    }
}
