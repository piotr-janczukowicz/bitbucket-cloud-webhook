package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestLinksHtmlBuilder {

    private String href;
    private String name;

    private BitbucketCloudWebhookPullrequestLinksHtmlBuilder() {}

    public static BitbucketCloudWebhookPullrequestLinksHtmlBuilder builder() {
        return new BitbucketCloudWebhookPullrequestLinksHtmlBuilder();
    }

    public static BitbucketCloudWebhookPullrequestLinksHtmlBuilder builder(final BitbucketCloudWebhookPullrequestLinksHtml from) {
        return new BitbucketCloudWebhookPullrequestLinksHtmlBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCloudWebhookPullrequestLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksHtmlBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookPullrequestLinksHtml build() {
        return new BitbucketCloudWebhookPullrequestLinksHtml(href, name);
    }
}
