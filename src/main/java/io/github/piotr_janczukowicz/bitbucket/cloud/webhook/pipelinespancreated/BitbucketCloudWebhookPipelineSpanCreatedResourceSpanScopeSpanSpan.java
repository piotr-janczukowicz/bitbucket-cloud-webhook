package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pipelinespancreated;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpan(
        @Nullable String name,
        @JsonProperty("traceId") @Nullable String traceId,
        @JsonProperty("spanId") @Nullable String spanId,
        @JsonProperty("parentSpanId") @Nullable String parentSpanId,
        @JsonProperty("startTimeUnixNano") @Nullable String startTimeUnixNano,
        @JsonProperty("endTimeUnixNano") @Nullable String endTimeUnixNano,
        @Nullable List<BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttribute> attributes,
        @Nullable List<BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEvent> events,
        @Nullable Integer kind,
        @Nullable BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanStatus status,
        @JsonProperty("droppedLinksCount") @Nullable Integer droppedLinksCount) {}
