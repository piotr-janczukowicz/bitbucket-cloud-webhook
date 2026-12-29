package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.issuecreated;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookIssue;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepository;

@Generated
public final class BitbucketCloudWebhookIssueCreatedEventBuilder {

    private BitbucketCloudWebhookAccount actor;
    private BitbucketCloudWebhookIssue issue;
    private BitbucketCloudWebhookRepository repository;

    private BitbucketCloudWebhookIssueCreatedEventBuilder() {}

    public static BitbucketCloudWebhookIssueCreatedEventBuilder builder() {
        return new BitbucketCloudWebhookIssueCreatedEventBuilder();
    }

    public static BitbucketCloudWebhookIssueCreatedEventBuilder builder(final BitbucketCloudWebhookIssueCreatedEvent from) {
        return new BitbucketCloudWebhookIssueCreatedEventBuilder()
                .actor(from.actor())
                .issue(from.issue())
                .repository(from.repository());
    }

    public BitbucketCloudWebhookIssueCreatedEventBuilder actor(final BitbucketCloudWebhookAccount actor) {
        this.actor = actor;
        return this;
    }

    public BitbucketCloudWebhookIssueCreatedEventBuilder issue(final BitbucketCloudWebhookIssue issue) {
        this.issue = issue;
        return this;
    }

    public BitbucketCloudWebhookIssueCreatedEventBuilder repository(final BitbucketCloudWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketCloudWebhookIssueCreatedEvent build() {
        return new BitbucketCloudWebhookIssueCreatedEvent(actor, issue, repository);
    }
}
