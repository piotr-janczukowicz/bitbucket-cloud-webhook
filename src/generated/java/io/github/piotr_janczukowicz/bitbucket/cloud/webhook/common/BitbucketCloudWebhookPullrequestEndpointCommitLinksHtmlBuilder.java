package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestEndpointCommitLinksHtmlBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookPullrequestEndpointCommitLinksHtmlBuilder() {}

    public static BitbucketCloudWebhookPullrequestEndpointCommitLinksHtmlBuilder builder() {
        return new BitbucketCloudWebhookPullrequestEndpointCommitLinksHtmlBuilder();
    }

    public static BitbucketCloudWebhookPullrequestEndpointCommitLinksHtmlBuilder builder(final BitbucketCloudWebhookPullrequestEndpointCommitLinksHtml from) {
        return new BitbucketCloudWebhookPullrequestEndpointCommitLinksHtmlBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookPullrequestEndpointCommitLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookPullrequestEndpointCommitLinksHtmlBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookPullrequestEndpointCommitLinksHtml build() {
        return new BitbucketCloudWebhookPullrequestEndpointCommitLinksHtml(href, name);
    }
}
