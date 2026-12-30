package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestLinksStatusesBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookPullrequestLinksStatusesBuilder() {}

    public static BitbucketCloudWebhookPullrequestLinksStatusesBuilder builder() {
        return new BitbucketCloudWebhookPullrequestLinksStatusesBuilder();
    }

    public static BitbucketCloudWebhookPullrequestLinksStatusesBuilder builder(final BitbucketCloudWebhookPullrequestLinksStatuses from) {
        return new BitbucketCloudWebhookPullrequestLinksStatusesBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookPullrequestLinksStatusesBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksStatusesBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksStatuses build() {
        return new BitbucketCloudWebhookPullrequestLinksStatuses(href, name);
    }
}
