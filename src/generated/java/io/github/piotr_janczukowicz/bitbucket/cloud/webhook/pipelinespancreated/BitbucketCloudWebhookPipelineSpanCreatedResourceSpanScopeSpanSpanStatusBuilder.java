package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pipelinespancreated;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanStatusBuilder {

    private Integer code;

    private BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanStatusBuilder() {}

    public static BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanStatusBuilder builder() {
        return new BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanStatusBuilder();
    }

    public static BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanStatusBuilder builder(final BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanStatus from) {
        return new BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanStatusBuilder()
                .code(from.code());
    }

    public BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanStatusBuilder code(final Integer code) {
        this.code = code;
        return this;
    }

    public BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanStatus build() {
        return new BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanStatus(code);
    }
}
