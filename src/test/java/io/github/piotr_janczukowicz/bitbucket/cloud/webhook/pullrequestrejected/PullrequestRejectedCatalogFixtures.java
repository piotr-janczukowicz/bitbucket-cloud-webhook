package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestrejected;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.CommonCatalogFixtures;

final class PullrequestRejectedCatalogFixtures {

    private PullrequestRejectedCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static BitbucketCloudWebhookPullrequestRejectedEvent webhookPullrequestRejectedEvent() {
        return BitbucketCloudWebhookPullrequestRejectedEventBuilder.builder()
                .actor(CommonCatalogFixtures.webhookAppUser())
                .pullrequest(CommonCatalogFixtures.webhookPullrequest())
                .repository(CommonCatalogFixtures.webhookRepository())
                .build();
    }
}
