package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repotransfer;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.Map;

final class RepoTransferCatalogFixtures {

    private RepoTransferCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static BitbucketCloudWebhookRepoTransferEvent webhookRepoTransferEvent() {
        return BitbucketCloudWebhookRepoTransferEventBuilder.builder()
                .actor(CommonCatalogFixtures.webhookAppUser())
                .repository(CommonCatalogFixtures.webhookRepository())
                .previousWorkspace(webhookWorkspace())
                .build();
    }

    static BitbucketCloudWebhookWorkspace webhookWorkspace() {
        return BitbucketCloudWebhookWorkspaceBuilder.builder()
                .type("type")
                .links(webhookWorkspaceLinks())
                .uuid("uuid")
                .name("name")
                .slug("slug")
                .isPrivate(true)
                .isPersonal(true)
                .enforcedSignedCommits(true)
                .isPrivacyEnforced(true)
                .forkingMode(BitbucketCloudWebhookWorkspaceForkingMode.ALLOW_FORKS)
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .additionalProperties(Map.of())
                .build();
    }

    static BitbucketCloudWebhookWorkspaceLinks webhookWorkspaceLinks() {
        return BitbucketCloudWebhookWorkspaceLinksBuilder.builder()
                .avatar(webhookWorkspaceLinksAvatar())
                .html(webhookWorkspaceLinksHtml())
                .members(webhookWorkspaceLinksMembers())
                .owners(webhookWorkspaceLinksOwners())
                .projects(webhookWorkspaceLinksProjects())
                .repositories(webhookWorkspaceLinksRepositories())
                .snippets(webhookWorkspaceLinksSnippets())
                .self(webhookWorkspaceLinksSelf())
                .build();
    }

    static BitbucketCloudWebhookWorkspaceLinksAvatar webhookWorkspaceLinksAvatar() {
        return BitbucketCloudWebhookWorkspaceLinksAvatarBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    static BitbucketCloudWebhookWorkspaceLinksHtml webhookWorkspaceLinksHtml() {
        return BitbucketCloudWebhookWorkspaceLinksHtmlBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    static BitbucketCloudWebhookWorkspaceLinksMembers webhookWorkspaceLinksMembers() {
        return BitbucketCloudWebhookWorkspaceLinksMembersBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    static BitbucketCloudWebhookWorkspaceLinksOwners webhookWorkspaceLinksOwners() {
        return BitbucketCloudWebhookWorkspaceLinksOwnersBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    static BitbucketCloudWebhookWorkspaceLinksProjects webhookWorkspaceLinksProjects() {
        return BitbucketCloudWebhookWorkspaceLinksProjectsBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    static BitbucketCloudWebhookWorkspaceLinksRepositories webhookWorkspaceLinksRepositories() {
        return BitbucketCloudWebhookWorkspaceLinksRepositoriesBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    static BitbucketCloudWebhookWorkspaceLinksSelf webhookWorkspaceLinksSelf() {
        return BitbucketCloudWebhookWorkspaceLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    static BitbucketCloudWebhookWorkspaceLinksSnippets webhookWorkspaceLinksSnippets() {
        return BitbucketCloudWebhookWorkspaceLinksSnippetsBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }
}
