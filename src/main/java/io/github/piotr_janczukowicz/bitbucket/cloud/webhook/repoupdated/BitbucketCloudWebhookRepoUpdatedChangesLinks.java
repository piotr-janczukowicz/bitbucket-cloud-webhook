package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repoupdated;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookRepoUpdatedChangesLinks(
        @JsonProperty("new") @Nullable BitbucketCloudWebhookRepoUpdatedChangesLinksNew newValue,
        @Nullable BitbucketCloudWebhookRepoUpdatedChangesLinksOld old) {}
