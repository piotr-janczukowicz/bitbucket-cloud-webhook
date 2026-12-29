package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookPullrequestRenderedReasonBuilder {

    private String raw;
    private BitbucketCloudWebhookPullrequestRenderedReasonMarkup markup;
    private String html;

    private BitbucketCloudWebhookPullrequestRenderedReasonBuilder() {}

    public static BitbucketCloudWebhookPullrequestRenderedReasonBuilder builder() {
        return new BitbucketCloudWebhookPullrequestRenderedReasonBuilder();
    }

    public static BitbucketCloudWebhookPullrequestRenderedReasonBuilder builder(final BitbucketCloudWebhookPullrequestRenderedReason from) {
        return new BitbucketCloudWebhookPullrequestRenderedReasonBuilder()
                .raw(from.raw())
                .markup(from.markup())
                .html(from.html());
    }

    public BitbucketCloudWebhookPullrequestRenderedReasonBuilder raw(final String raw) {
        this.raw = raw;
        return this;
    }

    public BitbucketCloudWebhookPullrequestRenderedReasonBuilder markup(final BitbucketCloudWebhookPullrequestRenderedReasonMarkup markup) {
        this.markup = markup;
        return this;
    }

    public BitbucketCloudWebhookPullrequestRenderedReasonBuilder html(final String html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookPullrequestRenderedReason build() {
        return new BitbucketCloudWebhookPullrequestRenderedReason(raw, markup, html);
    }
}
