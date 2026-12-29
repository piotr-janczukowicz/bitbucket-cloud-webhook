package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.issueupdated;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookIssue;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookIssueComment;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepository;

@Generated
public final class BitbucketCloudWebhookIssueUpdatedEventBuilder {

    private BitbucketCloudWebhookAccount actor;
    private BitbucketCloudWebhookIssue issue;
    private BitbucketCloudWebhookRepository repository;
    private BitbucketCloudWebhookIssueComment comment;
    private BitbucketCloudWebhookIssueUpdatedChanges changes;

    private BitbucketCloudWebhookIssueUpdatedEventBuilder() {}

    public static BitbucketCloudWebhookIssueUpdatedEventBuilder builder() {
        return new BitbucketCloudWebhookIssueUpdatedEventBuilder();
    }

    public static BitbucketCloudWebhookIssueUpdatedEventBuilder builder(final BitbucketCloudWebhookIssueUpdatedEvent from) {
        return new BitbucketCloudWebhookIssueUpdatedEventBuilder()
                .actor(from.actor())
                .issue(from.issue())
                .repository(from.repository())
                .comment(from.comment())
                .changes(from.changes());
    }

    public BitbucketCloudWebhookIssueUpdatedEventBuilder actor(final BitbucketCloudWebhookAccount actor) {
        this.actor = actor;
        return this;
    }

    public BitbucketCloudWebhookIssueUpdatedEventBuilder issue(final BitbucketCloudWebhookIssue issue) {
        this.issue = issue;
        return this;
    }

    public BitbucketCloudWebhookIssueUpdatedEventBuilder repository(final BitbucketCloudWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketCloudWebhookIssueUpdatedEventBuilder comment(final BitbucketCloudWebhookIssueComment comment) {
        this.comment = comment;
        return this;
    }

    public BitbucketCloudWebhookIssueUpdatedEventBuilder changes(final BitbucketCloudWebhookIssueUpdatedChanges changes) {
        this.changes = changes;
        return this;
    }

    public BitbucketCloudWebhookIssueUpdatedEvent build() {
        return new BitbucketCloudWebhookIssueUpdatedEvent(actor, issue, repository, comment, changes);
    }
}
