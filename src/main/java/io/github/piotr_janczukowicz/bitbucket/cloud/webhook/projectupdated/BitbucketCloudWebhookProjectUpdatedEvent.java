package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.projectupdated;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.BitbucketCloudWebhookEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookProject;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookProjectUpdatedEvent(
        @Nullable BitbucketCloudWebhookAccount actor,
        @Nullable BitbucketCloudWebhookProject project,
        @Nullable BitbucketCloudWebhookProjectUpdatedChanges changes)
        implements BitbucketCloudWebhookEvent {}
