package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestEndpointCommitLinksBuilder {

    private BitbucketCloudWebhookPullrequestEndpointCommitLinksSelf self;
    private BitbucketCloudWebhookPullrequestEndpointCommitLinksHtml html;

    private BitbucketCloudWebhookPullrequestEndpointCommitLinksBuilder() {}

    public static BitbucketCloudWebhookPullrequestEndpointCommitLinksBuilder builder() {
        return new BitbucketCloudWebhookPullrequestEndpointCommitLinksBuilder();
    }

    public static BitbucketCloudWebhookPullrequestEndpointCommitLinksBuilder builder(final BitbucketCloudWebhookPullrequestEndpointCommitLinks from) {
        return new BitbucketCloudWebhookPullrequestEndpointCommitLinksBuilder()
                .self(from.self())
                .html(from.html());
    }

    public BitbucketCloudWebhookPullrequestEndpointCommitLinksBuilder self(final BitbucketCloudWebhookPullrequestEndpointCommitLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketCloudWebhookPullrequestEndpointCommitLinksBuilder html(final BitbucketCloudWebhookPullrequestEndpointCommitLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookPullrequestEndpointCommitLinks build() {
        return new BitbucketCloudWebhookPullrequestEndpointCommitLinks(self, html);
    }
}
