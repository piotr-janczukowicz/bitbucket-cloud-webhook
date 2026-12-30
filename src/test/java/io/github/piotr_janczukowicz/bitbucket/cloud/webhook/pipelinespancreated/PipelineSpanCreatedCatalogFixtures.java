package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pipelinespancreated;

import java.util.List;

final class PipelineSpanCreatedCatalogFixtures {

    private PipelineSpanCreatedCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static BitbucketCloudWebhookPipelineSpanCreatedEvent webhookPipelineSpanCreatedEvent() {
        return BitbucketCloudWebhookPipelineSpanCreatedEventBuilder.builder()
                .resourceSpans(List.of(webhookPipelineSpanCreatedResourceSpan()))
                .build();
    }

    static BitbucketCloudWebhookPipelineSpanCreatedResourceSpan webhookPipelineSpanCreatedResourceSpan() {
        return BitbucketCloudWebhookPipelineSpanCreatedResourceSpanBuilder.builder()
                .scopeSpans(List.of(webhookPipelineSpanCreatedResourceSpanScopeSpan()))
                .build();
    }

    static BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpan
            webhookPipelineSpanCreatedResourceSpanScopeSpan() {
        return BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanBuilder.builder()
                .spans(List.of(webhookPipelineSpanCreatedResourceSpanScopeSpanSpan()))
                .build();
    }

    static BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpan
            webhookPipelineSpanCreatedResourceSpanScopeSpanSpan() {
        return BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanBuilder.builder()
                .name("name")
                .traceId("traceId")
                .spanId("spanId")
                .parentSpanId("parentSpanId")
                .startTimeUnixNano("startTimeUnixNano")
                .endTimeUnixNano("endTimeUnixNano")
                .attributes(List.of(webhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttribute()))
                .events(List.of(webhookPipelineSpanCreatedResourceSpanScopeSpanSpanEvent()))
                .kind(1)
                .status(webhookPipelineSpanCreatedResourceSpanScopeSpanSpanStatus())
                .droppedLinksCount(1)
                .build();
    }

    static BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttribute
            webhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttribute() {
        return BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttributeBuilder.builder()
                .key("key")
                .value(webhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttributeValue())
                .build();
    }

    static BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttributeValue
            webhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttributeValue() {
        return BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttributeValueBuilder.builder()
                .stringValue("stringValue")
                .build();
    }

    static BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEvent
            webhookPipelineSpanCreatedResourceSpanScopeSpanSpanEvent() {
        return BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventBuilder.builder()
                .timeUnixNano("timeUnixNano")
                .name("name")
                .attributes(List.of(webhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttribute()))
                .build();
    }

    static BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttribute
            webhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttribute() {
        return BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttributeBuilder.builder()
                .key("key")
                .value(webhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttributeValue())
                .build();
    }

    static BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttributeValue
            webhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttributeValue() {
        return BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttributeValueBuilder.builder()
                .stringValue("stringValue")
                .build();
    }

    static BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanStatus
            webhookPipelineSpanCreatedResourceSpanScopeSpanSpanStatus() {
        return BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanStatusBuilder.builder()
                .code(1)
                .build();
    }
}
