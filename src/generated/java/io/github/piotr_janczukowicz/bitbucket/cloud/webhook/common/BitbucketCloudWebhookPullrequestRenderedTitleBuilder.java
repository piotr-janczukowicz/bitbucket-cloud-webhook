package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestRenderedTitleBuilder {

    private String raw;
    private BitbucketCloudWebhookPullrequestRenderedTitleMarkup markup;
    private String html;
    private String type;

    private BitbucketCloudWebhookPullrequestRenderedTitleBuilder() {}

    public static BitbucketCloudWebhookPullrequestRenderedTitleBuilder builder() {
        return new BitbucketCloudWebhookPullrequestRenderedTitleBuilder();
    }

    public static BitbucketCloudWebhookPullrequestRenderedTitleBuilder builder(final BitbucketCloudWebhookPullrequestRenderedTitle from) {
        return new BitbucketCloudWebhookPullrequestRenderedTitleBuilder()
                .raw(from.raw())
                .markup(from.markup())
                .html(from.html())
                .type(from.type());
    }

    public BitbucketCloudWebhookPullrequestRenderedTitleBuilder raw(final String raw) {
        this.raw = raw;
        return this;
    }

    public BitbucketCloudWebhookPullrequestRenderedTitleBuilder markup(final BitbucketCloudWebhookPullrequestRenderedTitleMarkup markup) {
        this.markup = markup;
        return this;
    }

    public BitbucketCloudWebhookPullrequestRenderedTitleBuilder html(final String html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookPullrequestRenderedTitleBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookPullrequestRenderedTitle build() {
        return new BitbucketCloudWebhookPullrequestRenderedTitle(raw, markup, html, type);
    }
}
