package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repocreated;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.CommonCatalogFixtures;

final class RepoCreatedCatalogFixtures {

    private RepoCreatedCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static BitbucketCloudWebhookRepoCreatedEvent webhookRepoCreatedEvent() {
        return BitbucketCloudWebhookRepoCreatedEventBuilder.builder()
                .actor(CommonCatalogFixtures.webhookAppUser())
                .repository(CommonCatalogFixtures.webhookRepository())
                .build();
    }
}
