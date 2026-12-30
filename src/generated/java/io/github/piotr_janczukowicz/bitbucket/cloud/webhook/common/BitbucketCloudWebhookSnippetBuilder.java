package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketCloudWebhookSnippetBuilder {

    private String type;
    private Long id;
    private String title;
    private BitbucketCloudWebhookSnippetScm scm;
    private Instant createdOn;
    private Instant updatedOn;
    private BitbucketCloudWebhookAccount owner;
    private BitbucketCloudWebhookAccount creator;
    private Boolean isPrivate;
    private Map<String, Object> additionalProperties;

    private BitbucketCloudWebhookSnippetBuilder() {}

    public static BitbucketCloudWebhookSnippetBuilder builder() {
        return new BitbucketCloudWebhookSnippetBuilder();
    }

    public static BitbucketCloudWebhookSnippetBuilder builder(final BitbucketCloudWebhookSnippet from) {
        return new BitbucketCloudWebhookSnippetBuilder()
                .type(from.type())
                .id(from.id())
                .title(from.title())
                .scm(from.scm())
                .createdOn(from.createdOn())
                .updatedOn(from.updatedOn())
                .owner(from.owner())
                .creator(from.creator())
                .isPrivate(from.isPrivate())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCloudWebhookSnippetBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookSnippetBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public BitbucketCloudWebhookSnippetBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public BitbucketCloudWebhookSnippetBuilder scm(final BitbucketCloudWebhookSnippetScm scm) {
        this.scm = scm;
        return this;
    }

    public BitbucketCloudWebhookSnippetBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketCloudWebhookSnippetBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketCloudWebhookSnippetBuilder owner(final BitbucketCloudWebhookAccount owner) {
        this.owner = owner;
        return this;
    }

    public BitbucketCloudWebhookSnippetBuilder creator(final BitbucketCloudWebhookAccount creator) {
        this.creator = creator;
        return this;
    }

    public BitbucketCloudWebhookSnippetBuilder isPrivate(final Boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public BitbucketCloudWebhookSnippetBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCloudWebhookSnippet build() {
        return new BitbucketCloudWebhookSnippet(type, id, title, scm, createdOn, updatedOn, owner, creator, isPrivate, additionalProperties);
    }
}
