package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcreated;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.CommonCatalogFixtures;

final class PullrequestCreatedCatalogFixtures {

    private PullrequestCreatedCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static BitbucketCloudWebhookPullrequestCreatedEvent webhookPullrequestCreatedEvent() {
        return BitbucketCloudWebhookPullrequestCreatedEventBuilder.builder()
                .actor(CommonCatalogFixtures.webhookAppUser())
                .pullrequest(CommonCatalogFixtures.webhookPullrequest())
                .repository(CommonCatalogFixtures.webhookRepository())
                .build();
    }
}
