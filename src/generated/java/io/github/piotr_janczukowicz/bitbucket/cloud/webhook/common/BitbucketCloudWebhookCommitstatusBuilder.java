package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketCloudWebhookCommitstatusBuilder {

    private String type;
    private BitbucketCloudWebhookCommitstatusLinks links;
    private String key;
    private String refname;
    private String url;
    private BitbucketCloudWebhookCommitstatusState state;
    private String name;
    private String description;
    private Instant createdOn;
    private Instant updatedOn;
    private Map<String, Object> additionalProperties;

    private BitbucketCloudWebhookCommitstatusBuilder() {}

    public static BitbucketCloudWebhookCommitstatusBuilder builder() {
        return new BitbucketCloudWebhookCommitstatusBuilder();
    }

    public static BitbucketCloudWebhookCommitstatusBuilder builder(final BitbucketCloudWebhookCommitstatus from) {
        return new BitbucketCloudWebhookCommitstatusBuilder()
                .type(from.type())
                .links(from.links())
                .key(from.key())
                .refname(from.refname())
                .url(from.url())
                .state(from.state())
                .name(from.name())
                .description(from.description())
                .createdOn(from.createdOn())
                .updatedOn(from.updatedOn())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCloudWebhookCommitstatusBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookCommitstatusBuilder links(final BitbucketCloudWebhookCommitstatusLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCloudWebhookCommitstatusBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketCloudWebhookCommitstatusBuilder refname(final String refname) {
        this.refname = refname;
        return this;
    }

    public BitbucketCloudWebhookCommitstatusBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public BitbucketCloudWebhookCommitstatusBuilder state(final BitbucketCloudWebhookCommitstatusState state) {
        this.state = state;
        return this;
    }

    public BitbucketCloudWebhookCommitstatusBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookCommitstatusBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public BitbucketCloudWebhookCommitstatusBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketCloudWebhookCommitstatusBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketCloudWebhookCommitstatusBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCloudWebhookCommitstatus build() {
        return new BitbucketCloudWebhookCommitstatus(type, links, key, refname, url, state, name, description, createdOn, updatedOn, additionalProperties);
    }
}
