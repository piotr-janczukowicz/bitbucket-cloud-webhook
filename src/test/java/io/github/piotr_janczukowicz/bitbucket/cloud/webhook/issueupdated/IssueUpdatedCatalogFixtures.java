package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.issueupdated;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.CommonCatalogFixtures;

final class IssueUpdatedCatalogFixtures {

    private IssueUpdatedCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static BitbucketCloudWebhookIssueUpdatedChanges webhookIssueUpdatedChanges() {
        return BitbucketCloudWebhookIssueUpdatedChangesBuilder.builder()
                .status(webhookIssueUpdatedChangesStatus())
                .build();
    }

    static BitbucketCloudWebhookIssueUpdatedChangesStatus webhookIssueUpdatedChangesStatus() {
        return BitbucketCloudWebhookIssueUpdatedChangesStatusBuilder.builder()
                .old("old")
                .newValue("new")
                .build();
    }

    static BitbucketCloudWebhookIssueUpdatedEvent webhookIssueUpdatedEvent() {
        return BitbucketCloudWebhookIssueUpdatedEventBuilder.builder()
                .actor(CommonCatalogFixtures.webhookAppUser())
                .issue(CommonCatalogFixtures.webhookIssue())
                .repository(CommonCatalogFixtures.webhookRepository())
                .comment(CommonCatalogFixtures.webhookIssueComment())
                .changes(webhookIssueUpdatedChanges())
                .build();
    }
}
