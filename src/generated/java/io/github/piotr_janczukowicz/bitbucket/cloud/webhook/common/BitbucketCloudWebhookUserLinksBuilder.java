package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketCloudWebhookUserLinksBuilder {

    private BitbucketCloudWebhookLink avatar;
    private BitbucketCloudWebhookLink self;
    private BitbucketCloudWebhookLink html;
    private BitbucketCloudWebhookLink repositories;
    private Map<String, Object> additionalProperties;

    private BitbucketCloudWebhookUserLinksBuilder() {}

    public static BitbucketCloudWebhookUserLinksBuilder builder() {
        return new BitbucketCloudWebhookUserLinksBuilder();
    }

    public static BitbucketCloudWebhookUserLinksBuilder builder(final BitbucketCloudWebhookUserLinks from) {
        return new BitbucketCloudWebhookUserLinksBuilder()
                .avatar(from.avatar())
                .self(from.self())
                .html(from.html())
                .repositories(from.repositories())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCloudWebhookUserLinksBuilder avatar(final BitbucketCloudWebhookLink avatar) {
        this.avatar = avatar;
        return this;
    }

    public BitbucketCloudWebhookUserLinksBuilder self(final BitbucketCloudWebhookLink self) {
        this.self = self;
        return this;
    }

    public BitbucketCloudWebhookUserLinksBuilder html(final BitbucketCloudWebhookLink html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookUserLinksBuilder repositories(final BitbucketCloudWebhookLink repositories) {
        this.repositories = repositories;
        return this;
    }

    public BitbucketCloudWebhookUserLinksBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCloudWebhookUserLinks build() {
        return new BitbucketCloudWebhookUserLinks(avatar, self, html, repositories, additionalProperties);
    }
}
