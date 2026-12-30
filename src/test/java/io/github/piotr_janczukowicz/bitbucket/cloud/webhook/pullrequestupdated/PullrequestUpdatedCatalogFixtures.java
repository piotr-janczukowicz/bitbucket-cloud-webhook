package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestupdated;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.CommonCatalogFixtures;

final class PullrequestUpdatedCatalogFixtures {

    private PullrequestUpdatedCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static BitbucketCloudWebhookPullrequestUpdatedEvent webhookPullrequestUpdatedEvent() {
        return BitbucketCloudWebhookPullrequestUpdatedEventBuilder.builder()
                .actor(CommonCatalogFixtures.webhookAppUser())
                .pullrequest(CommonCatalogFixtures.webhookPullrequest())
                .repository(CommonCatalogFixtures.webhookRepository())
                .build();
    }
}
