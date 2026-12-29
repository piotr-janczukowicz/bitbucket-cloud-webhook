package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketCloudWebhookIssueCommentBuilder {

    private String type;
    private Long id;
    private Instant createdOn;
    private Instant updatedOn;
    private BitbucketCloudWebhookIssueCommentContent content;
    private BitbucketCloudWebhookAccount user;
    private Boolean deleted;
    private BitbucketCloudWebhookComment parent;
    private BitbucketCloudWebhookIssueCommentInline inline;
    private BitbucketCloudWebhookIssueCommentLinks links;
    private Map<String, Object> additionalProperties;

    private BitbucketCloudWebhookIssueCommentBuilder() {}

    public static BitbucketCloudWebhookIssueCommentBuilder builder() {
        return new BitbucketCloudWebhookIssueCommentBuilder();
    }

    public static BitbucketCloudWebhookIssueCommentBuilder builder(final BitbucketCloudWebhookIssueComment from) {
        return new BitbucketCloudWebhookIssueCommentBuilder()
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
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCloudWebhookIssueCommentBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookIssueCommentBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public BitbucketCloudWebhookIssueCommentBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketCloudWebhookIssueCommentBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketCloudWebhookIssueCommentBuilder content(final BitbucketCloudWebhookIssueCommentContent content) {
        this.content = content;
        return this;
    }

    public BitbucketCloudWebhookIssueCommentBuilder user(final BitbucketCloudWebhookAccount user) {
        this.user = user;
        return this;
    }

    public BitbucketCloudWebhookIssueCommentBuilder deleted(final Boolean deleted) {
        this.deleted = deleted;
        return this;
    }

    public BitbucketCloudWebhookIssueCommentBuilder parent(final BitbucketCloudWebhookComment parent) {
        this.parent = parent;
        return this;
    }

    public BitbucketCloudWebhookIssueCommentBuilder inline(final BitbucketCloudWebhookIssueCommentInline inline) {
        this.inline = inline;
        return this;
    }

    public BitbucketCloudWebhookIssueCommentBuilder links(final BitbucketCloudWebhookIssueCommentLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCloudWebhookIssueCommentBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCloudWebhookIssueComment build() {
        return new BitbucketCloudWebhookIssueComment(type, id, createdOn, updatedOn, content, user, deleted, parent, inline, links, additionalProperties);
    }
}
