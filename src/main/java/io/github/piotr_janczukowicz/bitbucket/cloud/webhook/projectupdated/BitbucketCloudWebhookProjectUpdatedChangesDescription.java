package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.projectupdated;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookProjectUpdatedChangesDescription(
        @Nullable String old, @JsonProperty("new") @Nullable String newValue) {}
