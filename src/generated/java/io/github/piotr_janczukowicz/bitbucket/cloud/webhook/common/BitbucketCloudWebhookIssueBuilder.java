package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class BitbucketCloudWebhookIssueBuilder {

    private Long id;
    private String component;
    private String title;
    private BitbucketCloudWebhookIssueContent content;
    private BitbucketCloudWebhookIssuePriority priority;
    private BitbucketCloudWebhookIssueState state;
    private BitbucketCloudWebhookIssueType type;
    private BitbucketCloudWebhookIssueMilestone milestone;
    private BitbucketCloudWebhookIssueVersion version;
    private Instant createdOn;
    private Instant updatedOn;
    private BitbucketCloudWebhookIssueLinks links;

    private BitbucketCloudWebhookIssueBuilder() {}

    public static BitbucketCloudWebhookIssueBuilder builder() {
        return new BitbucketCloudWebhookIssueBuilder();
    }

    public static BitbucketCloudWebhookIssueBuilder builder(final BitbucketCloudWebhookIssue from) {
        return new BitbucketCloudWebhookIssueBuilder()
                .id(from.id())
                .component(from.component())
                .title(from.title())
                .content(from.content())
                .priority(from.priority())
                .state(from.state())
                .type(from.type())
                .milestone(from.milestone())
                .version(from.version())
                .createdOn(from.createdOn())
                .updatedOn(from.updatedOn())
                .links(from.links());
    }

    public BitbucketCloudWebhookIssueBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public BitbucketCloudWebhookIssueBuilder component(final String component) {
        this.component = component;
        return this;
    }

    public BitbucketCloudWebhookIssueBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public BitbucketCloudWebhookIssueBuilder content(final BitbucketCloudWebhookIssueContent content) {
        this.content = content;
        return this;
    }

    public BitbucketCloudWebhookIssueBuilder priority(final BitbucketCloudWebhookIssuePriority priority) {
        this.priority = priority;
        return this;
    }

    public BitbucketCloudWebhookIssueBuilder state(final BitbucketCloudWebhookIssueState state) {
        this.state = state;
        return this;
    }

    public BitbucketCloudWebhookIssueBuilder type(final BitbucketCloudWebhookIssueType type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookIssueBuilder milestone(final BitbucketCloudWebhookIssueMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public BitbucketCloudWebhookIssueBuilder version(final BitbucketCloudWebhookIssueVersion version) {
        this.version = version;
        return this;
    }

    public BitbucketCloudWebhookIssueBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketCloudWebhookIssueBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketCloudWebhookIssueBuilder links(final BitbucketCloudWebhookIssueLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCloudWebhookIssue build() {
        return new BitbucketCloudWebhookIssue(id, component, title, content, priority, state, type, milestone, version, createdOn, updatedOn, links);
    }
}
