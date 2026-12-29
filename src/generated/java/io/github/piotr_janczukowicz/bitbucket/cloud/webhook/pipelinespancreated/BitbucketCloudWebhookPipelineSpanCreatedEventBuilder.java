package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pipelinespancreated;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketCloudWebhookPipelineSpanCreatedEventBuilder {

    private List<BitbucketCloudWebhookPipelineSpanCreatedResourceSpan> resourceSpans;

    private BitbucketCloudWebhookPipelineSpanCreatedEventBuilder() {}

    public static BitbucketCloudWebhookPipelineSpanCreatedEventBuilder builder() {
        return new BitbucketCloudWebhookPipelineSpanCreatedEventBuilder();
    }

    public static BitbucketCloudWebhookPipelineSpanCreatedEventBuilder builder(final BitbucketCloudWebhookPipelineSpanCreatedEvent from) {
        return new BitbucketCloudWebhookPipelineSpanCreatedEventBuilder()
                .resourceSpans(from.resourceSpans());
    }

    public BitbucketCloudWebhookPipelineSpanCreatedEventBuilder resourceSpans(final List<BitbucketCloudWebhookPipelineSpanCreatedResourceSpan> resourceSpans) {
        this.resourceSpans = resourceSpans;
        return this;
    }

    public BitbucketCloudWebhookPipelineSpanCreatedEvent build() {
        return new BitbucketCloudWebhookPipelineSpanCreatedEvent(resourceSpans);
    }
}
