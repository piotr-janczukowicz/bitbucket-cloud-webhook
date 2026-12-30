package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pipelinespancreated;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttributeValue(
        @JsonProperty("stringValue") @Nullable String stringValue) {}
