package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repoimported;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.CommonCatalogFixtures;

final class RepoImportedCatalogFixtures {

    private RepoImportedCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static BitbucketCloudWebhookRepoImportedEvent webhookRepoImportedEvent() {
        return BitbucketCloudWebhookRepoImportedEventBuilder.builder()
                .actor(CommonCatalogFixtures.webhookAppUser())
                .repository(CommonCatalogFixtures.webhookRepository())
                .build();
    }
}
