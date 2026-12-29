package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookIssueLinksSelfBuilder {

    private String href;

    private BitbucketCloudWebhookIssueLinksSelfBuilder() {}

    public static BitbucketCloudWebhookIssueLinksSelfBuilder builder() {
        return new BitbucketCloudWebhookIssueLinksSelfBuilder();
    }

    public static BitbucketCloudWebhookIssueLinksSelfBuilder builder(final BitbucketCloudWebhookIssueLinksSelf from) {
        return new BitbucketCloudWebhookIssueLinksSelfBuilder()
                .href(from.href());
    }

    public BitbucketCloudWebhookIssueLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookIssueLinksSelf build() {
        return new BitbucketCloudWebhookIssueLinksSelf(href);
    }
}
