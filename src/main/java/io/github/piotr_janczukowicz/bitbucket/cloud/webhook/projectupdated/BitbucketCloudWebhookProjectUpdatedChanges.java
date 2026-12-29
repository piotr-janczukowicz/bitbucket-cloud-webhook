package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.projectupdated;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookProjectUpdatedChanges(
        @Nullable BitbucketCloudWebhookProjectUpdatedChangesDescription description) {}
