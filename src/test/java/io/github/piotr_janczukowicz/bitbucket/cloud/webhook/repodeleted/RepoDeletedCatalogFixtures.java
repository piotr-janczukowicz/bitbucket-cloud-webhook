package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repodeleted;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.CommonCatalogFixtures;

final class RepoDeletedCatalogFixtures {

    private RepoDeletedCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static BitbucketCloudWebhookRepoDeletedEvent webhookRepoDeletedEvent() {
        return BitbucketCloudWebhookRepoDeletedEventBuilder.builder()
                .repository(CommonCatalogFixtures.webhookRepository())
                .actor(CommonCatalogFixtures.webhookAppUser())
                .build();
    }
}
