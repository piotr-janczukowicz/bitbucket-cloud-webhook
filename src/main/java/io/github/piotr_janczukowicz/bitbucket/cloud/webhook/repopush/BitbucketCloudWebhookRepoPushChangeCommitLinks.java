package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookRepoPushChangeCommitLinks(
        @Nullable BitbucketCloudWebhookRepoPushChangeCommitLinksSelf self,
        @Nullable BitbucketCloudWebhookRepoPushChangeCommitLinksHtml html,
        @Nullable BitbucketCloudWebhookRepoPushChangeCommitLinksDiff diff,
        @Nullable BitbucketCloudWebhookRepoPushChangeCommitLinksApprove approve,
        @Nullable BitbucketCloudWebhookRepoPushChangeCommitLinksComments comments,
        @Nullable BitbucketCloudWebhookRepoPushChangeCommitLinksStatuses statuses,
        @Nullable BitbucketCloudWebhookRepoPushChangeCommitLinksPatch patch) {}
