package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketCloudWebhookRepositoryBuilder {

    private String type;
    private BitbucketCloudWebhookRepositoryLinks links;
    private String uuid;
    private String fullName;
    private Boolean isPrivate;
    private BitbucketCloudWebhookRepository parent;
    private BitbucketCloudWebhookRepositoryScm scm;
    private BitbucketCloudWebhookAccount owner;
    private String name;
    private String description;
    private Instant createdOn;
    private Instant updatedOn;
    private Long size;
    private String language;
    private Boolean hasIssues;
    private Boolean hasWiki;
    private BitbucketCloudWebhookRepositoryForkPolicy forkPolicy;
    private Boolean enforcedSignedCommits;
    private BitbucketCloudWebhookProject project;
    private BitbucketCloudWebhookBranch mainbranch;
    private Map<String, Object> additionalProperties;

    private BitbucketCloudWebhookRepositoryBuilder() {}

    public static BitbucketCloudWebhookRepositoryBuilder builder() {
        return new BitbucketCloudWebhookRepositoryBuilder();
    }

    public static BitbucketCloudWebhookRepositoryBuilder builder(final BitbucketCloudWebhookRepository from) {
        return new BitbucketCloudWebhookRepositoryBuilder()
                .type(from.type())
                .links(from.links())
                .uuid(from.uuid())
                .fullName(from.fullName())
                .isPrivate(from.isPrivate())
                .parent(from.parent())
                .scm(from.scm())
                .owner(from.owner())
                .name(from.name())
                .description(from.description())
                .createdOn(from.createdOn())
                .updatedOn(from.updatedOn())
                .size(from.size())
                .language(from.language())
                .hasIssues(from.hasIssues())
                .hasWiki(from.hasWiki())
                .forkPolicy(from.forkPolicy())
                .enforcedSignedCommits(from.enforcedSignedCommits())
                .project(from.project())
                .mainbranch(from.mainbranch())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCloudWebhookRepositoryBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookRepositoryBuilder links(final BitbucketCloudWebhookRepositoryLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCloudWebhookRepositoryBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketCloudWebhookRepositoryBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public BitbucketCloudWebhookRepositoryBuilder isPrivate(final Boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public BitbucketCloudWebhookRepositoryBuilder parent(final BitbucketCloudWebhookRepository parent) {
        this.parent = parent;
        return this;
    }

    public BitbucketCloudWebhookRepositoryBuilder scm(final BitbucketCloudWebhookRepositoryScm scm) {
        this.scm = scm;
        return this;
    }

    public BitbucketCloudWebhookRepositoryBuilder owner(final BitbucketCloudWebhookAccount owner) {
        this.owner = owner;
        return this;
    }

    public BitbucketCloudWebhookRepositoryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookRepositoryBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public BitbucketCloudWebhookRepositoryBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketCloudWebhookRepositoryBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketCloudWebhookRepositoryBuilder size(final Long size) {
        this.size = size;
        return this;
    }

    public BitbucketCloudWebhookRepositoryBuilder language(final String language) {
        this.language = language;
        return this;
    }

    public BitbucketCloudWebhookRepositoryBuilder hasIssues(final Boolean hasIssues) {
        this.hasIssues = hasIssues;
        return this;
    }

    public BitbucketCloudWebhookRepositoryBuilder hasWiki(final Boolean hasWiki) {
        this.hasWiki = hasWiki;
        return this;
    }

    public BitbucketCloudWebhookRepositoryBuilder forkPolicy(final BitbucketCloudWebhookRepositoryForkPolicy forkPolicy) {
        this.forkPolicy = forkPolicy;
        return this;
    }

    public BitbucketCloudWebhookRepositoryBuilder enforcedSignedCommits(final Boolean enforcedSignedCommits) {
        this.enforcedSignedCommits = enforcedSignedCommits;
        return this;
    }

    public BitbucketCloudWebhookRepositoryBuilder project(final BitbucketCloudWebhookProject project) {
        this.project = project;
        return this;
    }

    public BitbucketCloudWebhookRepositoryBuilder mainbranch(final BitbucketCloudWebhookBranch mainbranch) {
        this.mainbranch = mainbranch;
        return this;
    }

    public BitbucketCloudWebhookRepositoryBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCloudWebhookRepository build() {
        return new BitbucketCloudWebhookRepository(type, links, uuid, fullName, isPrivate, parent, scm, owner, name, description, createdOn, updatedOn, size, language, hasIssues, hasWiki, forkPolicy, enforcedSignedCommits, project, mainbranch, additionalProperties);
    }
}
