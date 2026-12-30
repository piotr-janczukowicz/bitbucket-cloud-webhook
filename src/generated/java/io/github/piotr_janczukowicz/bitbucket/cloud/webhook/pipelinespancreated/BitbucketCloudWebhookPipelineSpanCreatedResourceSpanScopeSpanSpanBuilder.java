package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pipelinespancreated;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanBuilder {

    private String name;
    private String traceId;
    private String spanId;
    private String parentSpanId;
    private String startTimeUnixNano;
    private String endTimeUnixNano;
    private List<BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttribute> attributes;
    private List<BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEvent> events;
    private Integer kind;
    private BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanStatus status;
    private Integer droppedLinksCount;

    private BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanBuilder() {}

    public static BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanBuilder builder() {
        return new BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanBuilder();
    }

    public static BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanBuilder builder(final BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpan from) {
        return new BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanBuilder()
                .name(from.name())
                .traceId(from.traceId())
                .spanId(from.spanId())
                .parentSpanId(from.parentSpanId())
                .startTimeUnixNano(from.startTimeUnixNano())
                .endTimeUnixNano(from.endTimeUnixNano())
                .attributes(from.attributes())
                .events(from.events())
                .kind(from.kind())
                .status(from.status())
                .droppedLinksCount(from.droppedLinksCount());
    }

    public BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanBuilder traceId(final String traceId) {
        this.traceId = traceId;
        return this;
    }

    public BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanBuilder spanId(final String spanId) {
        this.spanId = spanId;
        return this;
    }

    public BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanBuilder parentSpanId(final String parentSpanId) {
        this.parentSpanId = parentSpanId;
        return this;
    }

    public BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanBuilder startTimeUnixNano(final String startTimeUnixNano) {
        this.startTimeUnixNano = startTimeUnixNano;
        return this;
    }

    public BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanBuilder endTimeUnixNano(final String endTimeUnixNano) {
        this.endTimeUnixNano = endTimeUnixNano;
        return this;
    }

    public BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanBuilder attributes(final List<BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttribute> attributes) {
        this.attributes = attributes;
        return this;
    }

    public BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanBuilder events(final List<BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEvent> events) {
        this.events = events;
        return this;
    }

    public BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanBuilder kind(final Integer kind) {
        this.kind = kind;
        return this;
    }

    public BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanBuilder status(final BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanStatus status) {
        this.status = status;
        return this;
    }

    public BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanBuilder droppedLinksCount(final Integer droppedLinksCount) {
        this.droppedLinksCount = droppedLinksCount;
        return this;
    }

    public BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpan build() {
        return new BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpan(name, traceId, spanId, parentSpanId, startTimeUnixNano, endTimeUnixNano, attributes, events, kind, status, droppedLinksCount);
    }
}
