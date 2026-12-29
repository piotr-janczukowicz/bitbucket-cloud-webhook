package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestLinksCommitsBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookPullrequestLinksCommitsBuilder() {}

    public static BitbucketCloudWebhookPullrequestLinksCommitsBuilder builder() {
        return new BitbucketCloudWebhookPullrequestLinksCommitsBuilder();
    }

    public static BitbucketCloudWebhookPullrequestLinksCommitsBuilder builder(final BitbucketCloudWebhookPullrequestLinksCommits from) {
        return new BitbucketCloudWebhookPullrequestLinksCommitsBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookPullrequestLinksCommitsBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksCommitsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksCommits build() {
        return new BitbucketCloudWebhookPullrequestLinksCommits(href, name);
    }
}
