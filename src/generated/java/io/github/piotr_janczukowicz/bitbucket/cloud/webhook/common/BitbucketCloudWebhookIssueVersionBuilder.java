package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookIssueVersionBuilder {

    private String name;

    private BitbucketCloudWebhookIssueVersionBuilder() {}

    public static BitbucketCloudWebhookIssueVersionBuilder builder() {
        return new BitbucketCloudWebhookIssueVersionBuilder();
    }

    public static BitbucketCloudWebhookIssueVersionBuilder builder(final BitbucketCloudWebhookIssueVersion from) {
        return new BitbucketCloudWebhookIssueVersionBuilder()
                .name(from.name());
    }

    public BitbucketCloudWebhookIssueVersionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookIssueVersion build() {
        return new BitbucketCloudWebhookIssueVersion(name);
    }
}
