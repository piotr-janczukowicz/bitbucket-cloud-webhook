package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookIssueMilestoneBuilder {

    private String name;

    private BitbucketCloudWebhookIssueMilestoneBuilder() {}

    public static BitbucketCloudWebhookIssueMilestoneBuilder builder() {
        return new BitbucketCloudWebhookIssueMilestoneBuilder();
    }

    public static BitbucketCloudWebhookIssueMilestoneBuilder builder(final BitbucketCloudWebhookIssueMilestone from) {
        return new BitbucketCloudWebhookIssueMilestoneBuilder()
                .name(from.name());
    }

    public BitbucketCloudWebhookIssueMilestoneBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookIssueMilestone build() {
        return new BitbucketCloudWebhookIssueMilestone(name);
    }
}
