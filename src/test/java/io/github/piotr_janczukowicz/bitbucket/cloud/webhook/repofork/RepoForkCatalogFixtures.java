package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repofork;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.CommonCatalogFixtures;

final class RepoForkCatalogFixtures {

    private RepoForkCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static BitbucketCloudWebhookRepoForkEvent webhookRepoForkEvent() {
        return BitbucketCloudWebhookRepoForkEventBuilder.builder()
                .actor(CommonCatalogFixtures.webhookAppUser())
                .repository(CommonCatalogFixtures.webhookRepository())
                .fork(CommonCatalogFixtures.webhookRepository())
                .build();
    }
}
