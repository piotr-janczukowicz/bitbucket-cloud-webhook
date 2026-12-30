package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketCloudWebhookProjectBuilder {

    private String type;
    private BitbucketCloudWebhookProjectLinks links;
    private String uuid;
    private String key;
    private BitbucketCloudWebhookTeam owner;
    private String name;
    private String description;
    private Boolean isPrivate;
    private Instant createdOn;
    private Instant updatedOn;
    private Boolean hasPubliclyVisibleRepos;
    private Boolean enforcedSignedCommits;
    private Map<String, Object> additionalProperties;

    private BitbucketCloudWebhookProjectBuilder() {}

    public static BitbucketCloudWebhookProjectBuilder builder() {
        return new BitbucketCloudWebhookProjectBuilder();
    }

    public static BitbucketCloudWebhookProjectBuilder builder(final BitbucketCloudWebhookProject from) {
        return new BitbucketCloudWebhookProjectBuilder()
                .type(from.type())
                .links(from.links())
                .uuid(from.uuid())
                .key(from.key())
                .owner(from.owner())
                .name(from.name())
                .description(from.description())
                .isPrivate(from.isPrivate())
                .createdOn(from.createdOn())
                .updatedOn(from.updatedOn())
                .hasPubliclyVisibleRepos(from.hasPubliclyVisibleRepos())
                .enforcedSignedCommits(from.enforcedSignedCommits())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCloudWebhookProjectBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookProjectBuilder links(final BitbucketCloudWebhookProjectLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCloudWebhookProjectBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketCloudWebhookProjectBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketCloudWebhookProjectBuilder owner(final BitbucketCloudWebhookTeam owner) {
        this.owner = owner;
        return this;
    }

    public BitbucketCloudWebhookProjectBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookProjectBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public BitbucketCloudWebhookProjectBuilder isPrivate(final Boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public BitbucketCloudWebhookProjectBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketCloudWebhookProjectBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketCloudWebhookProjectBuilder hasPubliclyVisibleRepos(final Boolean hasPubliclyVisibleRepos) {
        this.hasPubliclyVisibleRepos = hasPubliclyVisibleRepos;
        return this;
    }

    public BitbucketCloudWebhookProjectBuilder enforcedSignedCommits(final Boolean enforcedSignedCommits) {
        this.enforcedSignedCommits = enforcedSignedCommits;
        return this;
    }

    public BitbucketCloudWebhookProjectBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCloudWebhookProject build() {
        return new BitbucketCloudWebhookProject(type, links, uuid, key, owner, name, description, isPrivate, createdOn, updatedOn, hasPubliclyVisibleRepos, enforcedSignedCommits, additionalProperties);
    }
}
