package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.issuecommentcreated;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.CommonCatalogFixtures;

final class IssueCommentCreatedCatalogFixtures {

    private IssueCommentCreatedCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static BitbucketCloudWebhookIssueCommentCreatedEvent webhookIssueCommentCreatedEvent() {
        return BitbucketCloudWebhookIssueCommentCreatedEventBuilder.builder()
                .actor(CommonCatalogFixtures.webhookAppUser())
                .repository(CommonCatalogFixtures.webhookRepository())
                .issue(CommonCatalogFixtures.webhookIssue())
                .comment(CommonCatalogFixtures.webhookIssueComment())
                .build();
    }
}
