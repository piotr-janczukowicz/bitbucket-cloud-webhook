package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pipelinespancreated;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEvent(
        @JsonProperty("timeUnixNano") @Nullable String timeUnixNano,
        @Nullable String name,
        @Nullable List<BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttribute> attributes) {}
