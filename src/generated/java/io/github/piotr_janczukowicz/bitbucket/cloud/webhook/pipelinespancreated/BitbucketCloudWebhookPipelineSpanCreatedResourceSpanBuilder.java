package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pipelinespancreated;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketCloudWebhookPipelineSpanCreatedResourceSpanBuilder {

    private List<BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpan> scopeSpans;

    private BitbucketCloudWebhookPipelineSpanCreatedResourceSpanBuilder() {}

    public static BitbucketCloudWebhookPipelineSpanCreatedResourceSpanBuilder builder() {
        return new BitbucketCloudWebhookPipelineSpanCreatedResourceSpanBuilder();
    }

    public static BitbucketCloudWebhookPipelineSpanCreatedResourceSpanBuilder builder(final BitbucketCloudWebhookPipelineSpanCreatedResourceSpan from) {
        return new BitbucketCloudWebhookPipelineSpanCreatedResourceSpanBuilder()
                .scopeSpans(from.scopeSpans());
    }

    public BitbucketCloudWebhookPipelineSpanCreatedResourceSpanBuilder scopeSpans(final List<BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpan> scopeSpans) {
        this.scopeSpans = scopeSpans;
        return this;
    }

    public BitbucketCloudWebhookPipelineSpanCreatedResourceSpan build() {
        return new BitbucketCloudWebhookPipelineSpanCreatedResourceSpan(scopeSpans);
    }
}
