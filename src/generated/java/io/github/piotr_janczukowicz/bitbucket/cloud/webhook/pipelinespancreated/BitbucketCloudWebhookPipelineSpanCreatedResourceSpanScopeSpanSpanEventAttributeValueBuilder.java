package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pipelinespancreated;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttributeValueBuilder {

    private String stringValue;

    private BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttributeValueBuilder() {}

    public static BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttributeValueBuilder builder() {
        return new BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttributeValueBuilder();
    }

    public static BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttributeValueBuilder builder(final BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttributeValue from) {
        return new BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttributeValueBuilder()
                .stringValue(from.stringValue());
    }

    public BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttributeValueBuilder stringValue(final String stringValue) {
        this.stringValue = stringValue;
        return this;
    }

    public BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttributeValue build() {
        return new BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttributeValue(stringValue);
    }
}
