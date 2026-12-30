package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestchangesrequestcreated;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.CommonCatalogFixtures;
import java.time.Instant;

final class PullrequestChangesRequestCreatedCatalogFixtures {

    private PullrequestChangesRequestCreatedCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static BitbucketCloudWebhookPullrequestChangesRequestCreatedChangesRequest
            webhookPullrequestChangesRequestCreatedChangesRequest() {
        return BitbucketCloudWebhookPullrequestChangesRequestCreatedChangesRequestBuilder.builder()
                .date(Instant.parse("2026-01-01T00:00:00Z"))
                .user(CommonCatalogFixtures.webhookAppUser())
                .build();
    }

    static BitbucketCloudWebhookPullrequestChangesRequestCreatedEvent webhookPullrequestChangesRequestCreatedEvent() {
        return BitbucketCloudWebhookPullrequestChangesRequestCreatedEventBuilder.builder()
                .actor(CommonCatalogFixtures.webhookAppUser())
                .pullrequest(CommonCatalogFixtures.webhookPullrequest())
                .repository(CommonCatalogFixtures.webhookRepository())
                .changesRequest(webhookPullrequestChangesRequestCreatedChangesRequest())
                .build();
    }
}
