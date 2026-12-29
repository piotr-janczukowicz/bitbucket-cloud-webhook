package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repotransfer;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookWorkspaceLinksBuilder {

    private BitbucketCloudWebhookWorkspaceLinksAvatar avatar;
    private BitbucketCloudWebhookWorkspaceLinksHtml html;
    private BitbucketCloudWebhookWorkspaceLinksMembers members;
    private BitbucketCloudWebhookWorkspaceLinksOwners owners;
    private BitbucketCloudWebhookWorkspaceLinksProjects projects;
    private BitbucketCloudWebhookWorkspaceLinksRepositories repositories;
    private BitbucketCloudWebhookWorkspaceLinksSnippets snippets;
    private BitbucketCloudWebhookWorkspaceLinksSelf self;

    private BitbucketCloudWebhookWorkspaceLinksBuilder() {}

    public static BitbucketCloudWebhookWorkspaceLinksBuilder builder() {
        return new BitbucketCloudWebhookWorkspaceLinksBuilder();
    }

    public static BitbucketCloudWebhookWorkspaceLinksBuilder builder(final BitbucketCloudWebhookWorkspaceLinks from) {
        return new BitbucketCloudWebhookWorkspaceLinksBuilder()
                .avatar(from.avatar())
                .html(from.html())
                .members(from.members())
                .owners(from.owners())
                .projects(from.projects())
                .repositories(from.repositories())
                .snippets(from.snippets())
                .self(from.self());
    }

    public BitbucketCloudWebhookWorkspaceLinksBuilder avatar(final BitbucketCloudWebhookWorkspaceLinksAvatar avatar) {
        this.avatar = avatar;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceLinksBuilder html(final BitbucketCloudWebhookWorkspaceLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceLinksBuilder members(final BitbucketCloudWebhookWorkspaceLinksMembers members) {
        this.members = members;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceLinksBuilder owners(final BitbucketCloudWebhookWorkspaceLinksOwners owners) {
        this.owners = owners;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceLinksBuilder projects(final BitbucketCloudWebhookWorkspaceLinksProjects projects) {
        this.projects = projects;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceLinksBuilder repositories(final BitbucketCloudWebhookWorkspaceLinksRepositories repositories) {
        this.repositories = repositories;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceLinksBuilder snippets(final BitbucketCloudWebhookWorkspaceLinksSnippets snippets) {
        this.snippets = snippets;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceLinksBuilder self(final BitbucketCloudWebhookWorkspaceLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceLinks build() {
        return new BitbucketCloudWebhookWorkspaceLinks(avatar, html, members, owners, projects, repositories, snippets, self);
    }
}
