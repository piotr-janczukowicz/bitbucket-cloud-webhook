package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestpush;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.CommonCatalogFixtures;

final class PullrequestPushCatalogFixtures {

    private PullrequestPushCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static BitbucketCloudWebhookPullrequestPushEvent webhookPullrequestPushEvent() {
        return BitbucketCloudWebhookPullrequestPushEventBuilder.builder()
                .actor(CommonCatalogFixtures.webhookAppUser())
                .pullrequest(CommonCatalogFixtures.webhookPullrequest())
                .repository(CommonCatalogFixtures.webhookRepository())
                .build();
    }
}
