package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pipelinespancreated;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.BitbucketCloudWebhookEvent;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookPipelineSpanCreatedEvent(
        @JsonProperty("resourceSpans") @Nullable List<BitbucketCloudWebhookPipelineSpanCreatedResourceSpan> resourceSpans)
        implements BitbucketCloudWebhookEvent {}
