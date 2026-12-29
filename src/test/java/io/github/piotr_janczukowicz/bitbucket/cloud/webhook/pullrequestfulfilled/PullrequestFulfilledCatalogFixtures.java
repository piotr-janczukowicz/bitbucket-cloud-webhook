package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestfulfilled;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.CommonCatalogFixtures;

final class PullrequestFulfilledCatalogFixtures {

    private PullrequestFulfilledCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static BitbucketCloudWebhookPullrequestFulfilledEvent webhookPullrequestFulfilledEvent() {
        return BitbucketCloudWebhookPullrequestFulfilledEventBuilder.builder()
                .actor(CommonCatalogFixtures.webhookAppUser())
                .pullrequest(CommonCatalogFixtures.webhookPullrequest())
                .repository(CommonCatalogFixtures.webhookRepository())
                .build();
    }
}
