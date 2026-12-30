package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepositoryLinksPullrequestsBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookRepositoryLinksPullrequestsBuilder() {}

    public static BitbucketCloudWebhookRepositoryLinksPullrequestsBuilder builder() {
        return new BitbucketCloudWebhookRepositoryLinksPullrequestsBuilder();
    }

    public static BitbucketCloudWebhookRepositoryLinksPullrequestsBuilder builder(final BitbucketCloudWebhookRepositoryLinksPullrequests from) {
        return new BitbucketCloudWebhookRepositoryLinksPullrequestsBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookRepositoryLinksPullrequestsBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksPullrequestsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksPullrequests build() {
        return new BitbucketCloudWebhookRepositoryLinksPullrequests(href, name);
    }
}
