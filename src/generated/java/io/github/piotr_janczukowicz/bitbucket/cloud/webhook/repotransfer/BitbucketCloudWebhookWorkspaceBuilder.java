package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repotransfer;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketCloudWebhookWorkspaceBuilder {

    private String type;
    private BitbucketCloudWebhookWorkspaceLinks links;
    private String uuid;
    private String name;
    private String slug;
    private Boolean isPrivate;
    private Boolean isPersonal;
    private Boolean enforcedSignedCommits;
    private Boolean isPrivacyEnforced;
    private BitbucketCloudWebhookWorkspaceForkingMode forkingMode;
    private Instant createdOn;
    private Instant updatedOn;
    private Map<String, Object> additionalProperties;

    private BitbucketCloudWebhookWorkspaceBuilder() {}

    public static BitbucketCloudWebhookWorkspaceBuilder builder() {
        return new BitbucketCloudWebhookWorkspaceBuilder();
    }

    public static BitbucketCloudWebhookWorkspaceBuilder builder(final BitbucketCloudWebhookWorkspace from) {
        return new BitbucketCloudWebhookWorkspaceBuilder()
                .type(from.type())
                .links(from.links())
                .uuid(from.uuid())
                .name(from.name())
                .slug(from.slug())
                .isPrivate(from.isPrivate())
                .isPersonal(from.isPersonal())
                .enforcedSignedCommits(from.enforcedSignedCommits())
                .isPrivacyEnforced(from.isPrivacyEnforced())
                .forkingMode(from.forkingMode())
                .createdOn(from.createdOn())
                .updatedOn(from.updatedOn())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCloudWebhookWorkspaceBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceBuilder links(final BitbucketCloudWebhookWorkspaceLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceBuilder isPrivate(final Boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceBuilder isPersonal(final Boolean isPersonal) {
        this.isPersonal = isPersonal;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceBuilder enforcedSignedCommits(final Boolean enforcedSignedCommits) {
        this.enforcedSignedCommits = enforcedSignedCommits;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceBuilder isPrivacyEnforced(final Boolean isPrivacyEnforced) {
        this.isPrivacyEnforced = isPrivacyEnforced;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceBuilder forkingMode(final BitbucketCloudWebhookWorkspaceForkingMode forkingMode) {
        this.forkingMode = forkingMode;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketCloudWebhookWorkspaceBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCloudWebhookWorkspace build() {
        return new BitbucketCloudWebhookWorkspace(type, links, uuid, name, slug, isPrivate, isPersonal, enforcedSignedCommits, isPrivacyEnforced, forkingMode, createdOn, updatedOn, additionalProperties);
    }
}
