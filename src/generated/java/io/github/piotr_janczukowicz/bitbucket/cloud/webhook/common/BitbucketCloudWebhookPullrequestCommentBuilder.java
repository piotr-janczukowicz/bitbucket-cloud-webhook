package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketCloudWebhookPullrequestCommentBuilder {

    private String type;
    private Long id;
    private Instant createdOn;
    private Instant updatedOn;
    private BitbucketCloudWebhookPullrequestCommentContent content;
    private BitbucketCloudWebhookAccount user;
    private Boolean deleted;
    private BitbucketCloudWebhookComment parent;
    private BitbucketCloudWebhookPullrequestCommentInline inline;
    private BitbucketCloudWebhookPullrequestCommentLinks links;
    private BitbucketCloudWebhookPullrequest pullrequest;
    private BitbucketCloudWebhookCommentResolution resolution;
    private Boolean pending;
    private Map<String, Object> additionalProperties;

    private BitbucketCloudWebhookPullrequestCommentBuilder() {}

    public static BitbucketCloudWebhookPullrequestCommentBuilder builder() {
        return new BitbucketCloudWebhookPullrequestCommentBuilder();
    }

    public static BitbucketCloudWebhookPullrequestCommentBuilder builder(final BitbucketCloudWebhookPullrequestComment from) {
        return new BitbucketCloudWebhookPullrequestCommentBuilder()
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
                .pullrequest(from.pullrequest())
                .resolution(from.resolution())
                .pending(from.pending())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCloudWebhookPullrequestCommentBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentBuilder content(final BitbucketCloudWebhookPullrequestCommentContent content) {
        this.content = content;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentBuilder user(final BitbucketCloudWebhookAccount user) {
        this.user = user;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentBuilder deleted(final Boolean deleted) {
        this.deleted = deleted;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentBuilder parent(final BitbucketCloudWebhookComment parent) {
        this.parent = parent;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentBuilder inline(final BitbucketCloudWebhookPullrequestCommentInline inline) {
        this.inline = inline;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentBuilder links(final BitbucketCloudWebhookPullrequestCommentLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentBuilder pullrequest(final BitbucketCloudWebhookPullrequest pullrequest) {
        this.pullrequest = pullrequest;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentBuilder resolution(final BitbucketCloudWebhookCommentResolution resolution) {
        this.resolution = resolution;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentBuilder pending(final Boolean pending) {
        this.pending = pending;
        return this;
    }

    public BitbucketCloudWebhookPullrequestCommentBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCloudWebhookPullrequestComment build() {
        return new BitbucketCloudWebhookPullrequestComment(type, id, createdOn, updatedOn, content, user, deleted, parent, inline, links, pullrequest, resolution, pending, additionalProperties);
    }
}
