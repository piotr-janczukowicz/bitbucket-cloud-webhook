package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestLinksRequestChangesBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookPullrequestLinksRequestChangesBuilder() {}

    public static BitbucketCloudWebhookPullrequestLinksRequestChangesBuilder builder() {
        return new BitbucketCloudWebhookPullrequestLinksRequestChangesBuilder();
    }

    public static BitbucketCloudWebhookPullrequestLinksRequestChangesBuilder builder(final BitbucketCloudWebhookPullrequestLinksRequestChanges from) {
        return new BitbucketCloudWebhookPullrequestLinksRequestChangesBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookPullrequestLinksRequestChangesBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksRequestChangesBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksRequestChanges build() {
        return new BitbucketCloudWebhookPullrequestLinksRequestChanges(href, name);
    }
}
