package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepositoryLinksCloneBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookRepositoryLinksCloneBuilder() {}

    public static BitbucketCloudWebhookRepositoryLinksCloneBuilder builder() {
        return new BitbucketCloudWebhookRepositoryLinksCloneBuilder();
    }

    public static BitbucketCloudWebhookRepositoryLinksCloneBuilder builder(final BitbucketCloudWebhookRepositoryLinksClone from) {
        return new BitbucketCloudWebhookRepositoryLinksCloneBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookRepositoryLinksCloneBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksCloneBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksClone build() {
        return new BitbucketCloudWebhookRepositoryLinksClone(href, name);
    }
}
