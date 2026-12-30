package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repocommitstatusupdated;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.CommonCatalogFixtures;

final class RepoCommitStatusUpdatedCatalogFixtures {

    private RepoCommitStatusUpdatedCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static BitbucketCloudWebhookRepoCommitStatusUpdatedEvent webhookRepoCommitStatusUpdatedEvent() {
        return BitbucketCloudWebhookRepoCommitStatusUpdatedEventBuilder.builder()
                .actor(CommonCatalogFixtures.webhookAppUser())
                .repository(CommonCatalogFixtures.webhookRepository())
                .commitStatus(CommonCatalogFixtures.webhookCommitstatus())
                .build();
    }
}
