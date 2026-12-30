package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pipelinespancreated;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttributeBuilder {

    private String key;
    private BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttributeValue value;

    private BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttributeBuilder() {}

    public static BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttributeBuilder builder() {
        return new BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttributeBuilder();
    }

    public static BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttributeBuilder builder(final BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttribute from) {
        return new BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttributeBuilder()
                .key(from.key())
                .value(from.value());
    }

    public BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttributeBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttributeBuilder value(final BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttributeValue value) {
        this.value = value;
        return this;
    }

    public BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttribute build() {
        return new BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttribute(key, value);
    }
}
