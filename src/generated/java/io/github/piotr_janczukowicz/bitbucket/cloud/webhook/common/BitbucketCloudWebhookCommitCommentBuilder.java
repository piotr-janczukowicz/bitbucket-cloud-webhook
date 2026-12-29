package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketCloudWebhookCommitCommentBuilder {

    private String type;
    private Long id;
    private Instant createdOn;
    private Instant updatedOn;
    private BitbucketCloudWebhookCommitCommentContent content;
    private BitbucketCloudWebhookAccount user;
    private Boolean deleted;
    private BitbucketCloudWebhookComment parent;
    private BitbucketCloudWebhookCommitCommentInline inline;
    private BitbucketCloudWebhookCommitCommentLinks links;
    private BitbucketCloudWebhookCommit commit;
    private Map<String, Object> additionalProperties;

    private BitbucketCloudWebhookCommitCommentBuilder() {}

    public static BitbucketCloudWebhookCommitCommentBuilder builder() {
        return new BitbucketCloudWebhookCommitCommentBuilder();
    }

    public static BitbucketCloudWebhookCommitCommentBuilder builder(final BitbucketCloudWebhookCommitComment from) {
        return new BitbucketCloudWebhookCommitCommentBuilder()
                .type(from.type())
                .id(from.id())
                .createdOn(from.createdOn())
                .updatedOn(from.updatedOn())
                .content(from.content())
                .user(from.user())
                .deleted(from.deleted())
                .parent(from.parent())
                .inline(from.inline())
                .links(from.links())
                .commit(from.commit())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCloudWebhookCommitCommentBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookCommitCommentBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public BitbucketCloudWebhookCommitCommentBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketCloudWebhookCommitCommentBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketCloudWebhookCommitCommentBuilder content(final BitbucketCloudWebhookCommitCommentContent content) {
        this.content = content;
        return this;
    }

    public BitbucketCloudWebhookCommitCommentBuilder user(final BitbucketCloudWebhookAccount user) {
        this.user = user;
        return this;
    }

    public BitbucketCloudWebhookCommitCommentBuilder deleted(final Boolean deleted) {
        this.deleted = deleted;
        return this;
    }

    public BitbucketCloudWebhookCommitCommentBuilder parent(final BitbucketCloudWebhookComment parent) {
        this.parent = parent;
        return this;
    }

    public BitbucketCloudWebhookCommitCommentBuilder inline(final BitbucketCloudWebhookCommitCommentInline inline) {
        this.inline = inline;
        return this;
    }

    public BitbucketCloudWebhookCommitCommentBuilder links(final BitbucketCloudWebhookCommitCommentLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCloudWebhookCommitCommentBuilder commit(final BitbucketCloudWebhookCommit commit) {
        this.commit = commit;
        return this;
    }

    public BitbucketCloudWebhookCommitCommentBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCloudWebhookCommitComment build() {
        return new BitbucketCloudWebhookCommitComment(type, id, createdOn, updatedOn, content, user, deleted, parent, inline, links, commit, additionalProperties);
    }
}
