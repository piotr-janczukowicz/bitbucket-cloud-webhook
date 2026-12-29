package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookRepositoryLinks(
        @Nullable BitbucketCloudWebhookRepositoryLinksSelf self,
        @Nullable BitbucketCloudWebhookRepositoryLinksHtml html,
        @Nullable BitbucketCloudWebhookRepositoryLinksAvatar avatar,
        @Nullable BitbucketCloudWebhookRepositoryLinksPullrequests pullrequests,
        @Nullable BitbucketCloudWebhookRepositoryLinksCommits commits,
        @Nullable BitbucketCloudWebhookRepositoryLinksForks forks,
        @Nullable BitbucketCloudWebhookRepositoryLinksWatchers watchers,
        @Nullable BitbucketCloudWebhookRepositoryLinksDownloads downloads,
        @JsonProperty("clone") @Nullable List<BitbucketCloudWebhookRepositoryLinksClone> cloneValue,
        @Nullable BitbucketCloudWebhookRepositoryLinksHooks hooks,
        @Nullable BitbucketCloudWebhookRepositoryLinksBranches branches,
        @Nullable BitbucketCloudWebhookRepositoryLinksSource source,
        @Nullable BitbucketCloudWebhookRepositoryLinksTags tags) {}
