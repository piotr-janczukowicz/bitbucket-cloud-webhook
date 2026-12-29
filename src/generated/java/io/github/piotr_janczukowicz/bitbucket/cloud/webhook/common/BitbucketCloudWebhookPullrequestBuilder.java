package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketCloudWebhookPullrequestBuilder {

    private String type;
    private BitbucketCloudWebhookPullrequestLinks links;
    private Long id;
    private String title;
    private BitbucketCloudWebhookPullrequestRendered rendered;
    private BitbucketCloudWebhookPullrequestSummary summary;
    private BitbucketCloudWebhookPullrequestState state;
    private BitbucketCloudWebhookAccount author;
    private BitbucketCloudWebhookPullrequestEndpoint source;
    private BitbucketCloudWebhookPullrequestEndpoint destination;
    private BitbucketCloudWebhookPullrequestMergeCommit mergeCommit;
    private Integer commentCount;
    private Integer taskCount;
    private Boolean closeSourceBranch;
    private BitbucketCloudWebhookAccount closedBy;
    private String reason;
    private Instant createdOn;
    private Instant updatedOn;
    private Instant closedOn;
    private List<BitbucketCloudWebhookAccount> reviewers;
    private List<BitbucketCloudWebhookParticipant> participants;
    private Boolean draft;
    private Boolean queued;
    private Map<String, Object> additionalProperties;

    private BitbucketCloudWebhookPullrequestBuilder() {}

    public static BitbucketCloudWebhookPullrequestBuilder builder() {
        return new BitbucketCloudWebhookPullrequestBuilder();
    }

    public static BitbucketCloudWebhookPullrequestBuilder builder(final BitbucketCloudWebhookPullrequest from) {
        return new BitbucketCloudWebhookPullrequestBuilder()
                .type(from.type())
                .links(from.links())
                .id(from.id())
                .title(from.title())
                .rendered(from.rendered())
                .summary(from.summary())
                .state(from.state())
                .author(from.author())
                .source(from.source())
                .destination(from.destination())
                .mergeCommit(from.mergeCommit())
                .commentCount(from.commentCount())
                .taskCount(from.taskCount())
                .closeSourceBranch(from.closeSourceBranch())
                .closedBy(from.closedBy())
                .reason(from.reason())
                .createdOn(from.createdOn())
                .updatedOn(from.updatedOn())
                .closedOn(from.closedOn())
                .reviewers(from.reviewers())
                .participants(from.participants())
                .draft(from.draft())
                .queued(from.queued())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCloudWebhookPullrequestBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookPullrequestBuilder links(final BitbucketCloudWebhookPullrequestLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCloudWebhookPullrequestBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public BitbucketCloudWebhookPullrequestBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public BitbucketCloudWebhookPullrequestBuilder rendered(final BitbucketCloudWebhookPullrequestRendered rendered) {
        this.rendered = rendered;
        return this;
    }

    public BitbucketCloudWebhookPullrequestBuilder summary(final BitbucketCloudWebhookPullrequestSummary summary) {
        this.summary = summary;
        return this;
    }

    public BitbucketCloudWebhookPullrequestBuilder state(final BitbucketCloudWebhookPullrequestState state) {
        this.state = state;
        return this;
    }

    public BitbucketCloudWebhookPullrequestBuilder author(final BitbucketCloudWebhookAccount author) {
        this.author = author;
        return this;
    }

    public BitbucketCloudWebhookPullrequestBuilder source(final BitbucketCloudWebhookPullrequestEndpoint source) {
        this.source = source;
        return this;
    }

    public BitbucketCloudWebhookPullrequestBuilder destination(final BitbucketCloudWebhookPullrequestEndpoint destination) {
        this.destination = destination;
        return this;
    }

    public BitbucketCloudWebhookPullrequestBuilder mergeCommit(final BitbucketCloudWebhookPullrequestMergeCommit mergeCommit) {
        this.mergeCommit = mergeCommit;
        return this;
    }

    public BitbucketCloudWebhookPullrequestBuilder commentCount(final Integer commentCount) {
        this.commentCount = commentCount;
        return this;
    }

    public BitbucketCloudWebhookPullrequestBuilder taskCount(final Integer taskCount) {
        this.taskCount = taskCount;
        return this;
    }

    public BitbucketCloudWebhookPullrequestBuilder closeSourceBranch(final Boolean closeSourceBranch) {
        this.closeSourceBranch = closeSourceBranch;
        return this;
    }

    public BitbucketCloudWebhookPullrequestBuilder closedBy(final BitbucketCloudWebhookAccount closedBy) {
        this.closedBy = closedBy;
        return this;
    }

    public BitbucketCloudWebhookPullrequestBuilder reason(final String reason) {
        this.reason = reason;
        return this;
    }

    public BitbucketCloudWebhookPullrequestBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketCloudWebhookPullrequestBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketCloudWebhookPullrequestBuilder closedOn(final Instant closedOn) {
        this.closedOn = closedOn;
        return this;
    }

    public BitbucketCloudWebhookPullrequestBuilder reviewers(final List<BitbucketCloudWebhookAccount> reviewers) {
        this.reviewers = reviewers;
        return this;
    }

    public BitbucketCloudWebhookPullrequestBuilder participants(final List<BitbucketCloudWebhookParticipant> participants) {
        this.participants = participants;
        return this;
    }

    public BitbucketCloudWebhookPullrequestBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public BitbucketCloudWebhookPullrequestBuilder queued(final Boolean queued) {
        this.queued = queued;
        return this;
    }

    public BitbucketCloudWebhookPullrequestBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCloudWebhookPullrequest build() {
        return new BitbucketCloudWebhookPullrequest(type, links, id, title, rendered, summary, state, author, source, destination, mergeCommit, commentCount, taskCount, closeSourceBranch, closedBy, reason, createdOn, updatedOn, closedOn, reviewers, participants, draft, queued, additionalProperties);
    }
}
