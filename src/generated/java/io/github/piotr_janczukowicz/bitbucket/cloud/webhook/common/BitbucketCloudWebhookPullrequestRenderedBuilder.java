package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestRenderedBuilder {

    private BitbucketCloudWebhookPullrequestRenderedTitle title;
    private BitbucketCloudWebhookPullrequestRenderedDescription description;
    private BitbucketCloudWebhookPullrequestRenderedReason reason;

    private BitbucketCloudWebhookPullrequestRenderedBuilder() {}

    public static BitbucketCloudWebhookPullrequestRenderedBuilder builder() {
        return new BitbucketCloudWebhookPullrequestRenderedBuilder();
    }

    public static BitbucketCloudWebhookPullrequestRenderedBuilder builder(final BitbucketCloudWebhookPullrequestRendered from) {
        return new BitbucketCloudWebhookPullrequestRenderedBuilder()
                .title(from.title())
                .description(from.description())
                .reason(from.reason());
    }

    public BitbucketCloudWebhookPullrequestRenderedBuilder title(final BitbucketCloudWebhookPullrequestRenderedTitle title) {
        this.title = title;
        return this;
    }

    public BitbucketCloudWebhookPullrequestRenderedBuilder description(final BitbucketCloudWebhookPullrequestRenderedDescription description) {
        this.description = description;
        return this;
    }

    public BitbucketCloudWebhookPullrequestRenderedBuilder reason(final BitbucketCloudWebhookPullrequestRenderedReason reason) {
        this.reason = reason;
        return this;
    }

    public BitbucketCloudWebhookPullrequestRendered build() {
        return new BitbucketCloudWebhookPullrequestRendered(title, description, reason);
    }
}
