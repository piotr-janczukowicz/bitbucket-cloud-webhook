package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.issuecommentcreated;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookIssue;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookIssueComment;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepository;

@Generated
public final class BitbucketCloudWebhookIssueCommentCreatedEventBuilder {

    private BitbucketCloudWebhookAccount actor;
    private BitbucketCloudWebhookRepository repository;
    private BitbucketCloudWebhookIssue issue;
    private BitbucketCloudWebhookIssueComment comment;

    private BitbucketCloudWebhookIssueCommentCreatedEventBuilder() {}

    public static BitbucketCloudWebhookIssueCommentCreatedEventBuilder builder() {
        return new BitbucketCloudWebhookIssueCommentCreatedEventBuilder();
    }

    public static BitbucketCloudWebhookIssueCommentCreatedEventBuilder builder(final BitbucketCloudWebhookIssueCommentCreatedEvent from) {
        return new BitbucketCloudWebhookIssueCommentCreatedEventBuilder()
                .actor(from.actor())
                .repository(from.repository())
                .issue(from.issue())
                .comment(from.comment());
    }

    public BitbucketCloudWebhookIssueCommentCreatedEventBuilder actor(final BitbucketCloudWebhookAccount actor) {
        this.actor = actor;
        return this;
    }

    public BitbucketCloudWebhookIssueCommentCreatedEventBuilder repository(final BitbucketCloudWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketCloudWebhookIssueCommentCreatedEventBuilder issue(final BitbucketCloudWebhookIssue issue) {
        this.issue = issue;
        return this;
    }

    public BitbucketCloudWebhookIssueCommentCreatedEventBuilder comment(final BitbucketCloudWebhookIssueComment comment) {
        this.comment = comment;
        return this;
    }

    public BitbucketCloudWebhookIssueCommentCreatedEvent build() {
        return new BitbucketCloudWebhookIssueCommentCreatedEvent(actor, repository, issue, comment);
    }
}
