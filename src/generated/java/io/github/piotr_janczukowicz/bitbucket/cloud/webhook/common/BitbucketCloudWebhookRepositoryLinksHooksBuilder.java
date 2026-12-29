package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepositoryLinksHooksBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookRepositoryLinksHooksBuilder() {}

    public static BitbucketCloudWebhookRepositoryLinksHooksBuilder builder() {
        return new BitbucketCloudWebhookRepositoryLinksHooksBuilder();
    }

    public static BitbucketCloudWebhookRepositoryLinksHooksBuilder builder(final BitbucketCloudWebhookRepositoryLinksHooks from) {
        return new BitbucketCloudWebhookRepositoryLinksHooksBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookRepositoryLinksHooksBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksHooksBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksHooks build() {
        return new BitbucketCloudWebhookRepositoryLinksHooks(href, name);
    }
}
