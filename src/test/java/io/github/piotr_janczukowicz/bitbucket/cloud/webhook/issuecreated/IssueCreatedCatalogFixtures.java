package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.issuecreated;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.CommonCatalogFixtures;

final class IssueCreatedCatalogFixtures {

    private IssueCreatedCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static BitbucketCloudWebhookIssueCreatedEvent webhookIssueCreatedEvent() {
        return BitbucketCloudWebhookIssueCreatedEventBuilder.builder()
                .actor(CommonCatalogFixtures.webhookAppUser())
                .issue(CommonCatalogFixtures.webhookIssue())
                .repository(CommonCatalogFixtures.webhookRepository())
                .build();
    }
}
