package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pipelinespancreated;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttributeValueBuilder {

    private String stringValue;

    private BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttributeValueBuilder() {}

    public static BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttributeValueBuilder builder() {
        return new BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttributeValueBuilder();
    }

    public static BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttributeValueBuilder builder(final BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttributeValue from) {
        return new BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttributeValueBuilder()
                .stringValue(from.stringValue());
    }

    public BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttributeValueBuilder stringValue(final String stringValue) {
        this.stringValue = stringValue;
        return this;
    }

    public BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttributeValue build() {
        return new BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttributeValue(stringValue);
    }
}
