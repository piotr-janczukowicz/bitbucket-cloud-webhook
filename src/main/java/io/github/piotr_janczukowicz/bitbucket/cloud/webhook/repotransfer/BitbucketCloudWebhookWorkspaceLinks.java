package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repotransfer;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookWorkspaceLinks(
        @Nullable BitbucketCloudWebhookWorkspaceLinksAvatar avatar,
        @Nullable BitbucketCloudWebhookWorkspaceLinksHtml html,
        @Nullable BitbucketCloudWebhookWorkspaceLinksMembers members,
        @Nullable BitbucketCloudWebhookWorkspaceLinksOwners owners,
        @Nullable BitbucketCloudWebhookWorkspaceLinksProjects projects,
        @Nullable BitbucketCloudWebhookWorkspaceLinksRepositories repositories,
        @Nullable BitbucketCloudWebhookWorkspaceLinksSnippets snippets,
        @Nullable BitbucketCloudWebhookWorkspaceLinksSelf self) {}
