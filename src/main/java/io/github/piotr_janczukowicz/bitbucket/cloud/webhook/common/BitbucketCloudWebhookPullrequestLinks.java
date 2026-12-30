package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookPullrequestLinks(
        @Nullable BitbucketCloudWebhookPullrequestLinksSelf self,
        @Nullable BitbucketCloudWebhookPullrequestLinksHtml html,
        @Nullable BitbucketCloudWebhookPullrequestLinksCommits commits,
        @Nullable BitbucketCloudWebhookPullrequestLinksApprove approve,
        @Nullable BitbucketCloudWebhookPullrequestLinksDiff diff,
        @Nullable BitbucketCloudWebhookPullrequestLinksDiffstat diffstat,
        @Nullable BitbucketCloudWebhookPullrequestLinksComments comments,
        @Nullable BitbucketCloudWebhookPullrequestLinksActivity activity,
        @Nullable BitbucketCloudWebhookPullrequestLinksMerge merge,
        @Nullable BitbucketCloudWebhookPullrequestLinksDecline decline,
        @Nullable BitbucketCloudWebhookPullrequestLinksMergeabilityChecks mergeabilityChecks,
        @JsonProperty("request-changes") @Nullable BitbucketCloudWebhookPullrequestLinksRequestChanges requestChanges,
        @Nullable BitbucketCloudWebhookPullrequestLinksStatuses statuses) {}
