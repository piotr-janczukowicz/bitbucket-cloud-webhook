package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pipelinespancreated;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanStatus(
        @Nullable Integer code) {}
