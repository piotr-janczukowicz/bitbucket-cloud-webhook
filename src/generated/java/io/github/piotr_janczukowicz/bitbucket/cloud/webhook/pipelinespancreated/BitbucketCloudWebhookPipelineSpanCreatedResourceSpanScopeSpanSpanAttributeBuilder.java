package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pipelinespancreated;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttributeBuilder {

    private String key;
    private BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttributeValue value;

    private BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttributeBuilder() {}

    public static BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttributeBuilder builder() {
        return new BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttributeBuilder();
    }

    public static BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttributeBuilder builder(final BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttribute from) {
        return new BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttributeBuilder()
                .key(from.key())
                .value(from.value());
    }

    public BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttributeBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttributeBuilder value(final BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttributeValue value) {
        this.value = value;
        return this;
    }

    public BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttribute build() {
        return new BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttribute(key, value);
    }
}
