package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookProjectLinksBuilder {

    private BitbucketCloudWebhookProjectLinksHtml html;
    private BitbucketCloudWebhookProjectLinksAvatar avatar;
    private BitbucketCloudWebhookProjectLinksSelf self;

    private BitbucketCloudWebhookProjectLinksBuilder() {}

    public static BitbucketCloudWebhookProjectLinksBuilder builder() {
        return new BitbucketCloudWebhookProjectLinksBuilder();
    }

    public static BitbucketCloudWebhookProjectLinksBuilder builder(final BitbucketCloudWebhookProjectLinks from) {
        return new BitbucketCloudWebhookProjectLinksBuilder()
                .html(from.html())
                .avatar(from.avatar())
                .self(from.self());
    }

    public BitbucketCloudWebhookProjectLinksBuilder html(final BitbucketCloudWebhookProjectLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookProjectLinksBuilder avatar(final BitbucketCloudWebhookProjectLinksAvatar avatar) {
        this.avatar = avatar;
        return this;
    }

    public BitbucketCloudWebhookProjectLinksBuilder self(final BitbucketCloudWebhookProjectLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketCloudWebhookProjectLinks build() {
        return new BitbucketCloudWebhookProjectLinks(html, avatar, self);
    }
}
