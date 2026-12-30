package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pipelinespancreated;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanBuilder {

    private List<BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpan> spans;

    private BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanBuilder() {}

    public static BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanBuilder builder() {
        return new BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanBuilder();
    }

    public static BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanBuilder builder(final BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpan from) {
        return new BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanBuilder()
                .spans(from.spans());
    }

    public BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanBuilder spans(final List<BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpan> spans) {
        this.spans = spans;
        return this;
    }

    public BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpan build() {
        return new BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpan(spans);
    }
}
