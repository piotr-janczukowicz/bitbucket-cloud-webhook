package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookIssue(
        @Nullable Long id,
        @Nullable String component,
        @Nullable String title,
        @Nullable BitbucketCloudWebhookIssueContent content,
        @Nullable BitbucketCloudWebhookIssuePriority priority,
        @Nullable BitbucketCloudWebhookIssueState state,
        @Nullable BitbucketCloudWebhookIssueType type,
        @Nullable BitbucketCloudWebhookIssueMilestone milestone,
        @Nullable BitbucketCloudWebhookIssueVersion version,
        @Nullable Instant createdOn,
        @Nullable Instant updatedOn,
        @Nullable BitbucketCloudWebhookIssueLinks links) {}
