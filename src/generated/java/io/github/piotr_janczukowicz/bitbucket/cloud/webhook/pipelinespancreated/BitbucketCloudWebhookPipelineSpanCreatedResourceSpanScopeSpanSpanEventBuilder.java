package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pipelinespancreated;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventBuilder {

    private String timeUnixNano;
    private String name;
    private List<BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttribute> attributes;

    private BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventBuilder() {}

    public static BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventBuilder builder() {
        return new BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventBuilder();
    }

    public static BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventBuilder builder(final BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEvent from) {
        return new BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventBuilder()
                .timeUnixNano(from.timeUnixNano())
                .name(from.name())
                .attributes(from.attributes());
    }

    public BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventBuilder timeUnixNano(final String timeUnixNano) {
        this.timeUnixNano = timeUnixNano;
        return this;
    }

    public BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventBuilder attributes(final List<BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttribute> attributes) {
        this.attributes = attributes;
        return this;
    }

    public BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEvent build() {
        return new BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEvent(timeUnixNano, name, attributes);
    }
}
