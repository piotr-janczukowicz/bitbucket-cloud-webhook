package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repocommitstatuscreated;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.CommonCatalogFixtures;

final class RepoCommitStatusCreatedCatalogFixtures {

    private RepoCommitStatusCreatedCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static BitbucketCloudWebhookRepoCommitStatusCreatedEvent webhookRepoCommitStatusCreatedEvent() {
        return BitbucketCloudWebhookRepoCommitStatusCreatedEventBuilder.builder()
                .actor(CommonCatalogFixtures.webhookAppUser())
                .repository(CommonCatalogFixtures.webhookRepository())
                .commitStatus(CommonCatalogFixtures.webhookCommitstatus())
                .build();
    }
}
