package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestRenderedDescriptionBuilder {

    private String raw;
    private BitbucketCloudWebhookPullrequestRenderedDescriptionMarkup markup;
    private String html;
    private String type;

    private BitbucketCloudWebhookPullrequestRenderedDescriptionBuilder() {}

    public static BitbucketCloudWebhookPullrequestRenderedDescriptionBuilder builder() {
        return new BitbucketCloudWebhookPullrequestRenderedDescriptionBuilder();
    }

    public static BitbucketCloudWebhookPullrequestRenderedDescriptionBuilder builder(final BitbucketCloudWebhookPullrequestRenderedDescription from) {
        return new BitbucketCloudWebhookPullrequestRenderedDescriptionBuilder()
                .raw(from.raw())
                .markup(from.markup())
                .html(from.html())
                .type(from.type());
    }

    public BitbucketCloudWebhookPullrequestRenderedDescriptionBuilder raw(final String raw) {
        this.raw = raw;
        return this;
    }

    public BitbucketCloudWebhookPullrequestRenderedDescriptionBuilder markup(final BitbucketCloudWebhookPullrequestRenderedDescriptionMarkup markup) {
        this.markup = markup;
        return this;
    }

    public BitbucketCloudWebhookPullrequestRenderedDescriptionBuilder html(final String html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookPullrequestRenderedDescriptionBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookPullrequestRenderedDescription build() {
        return new BitbucketCloudWebhookPullrequestRenderedDescription(raw, markup, html, type);
    }
}
