package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestchangesrequestremoved;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.CommonCatalogFixtures;
import java.time.Instant;

final class PullrequestChangesRequestRemovedCatalogFixtures {

    private PullrequestChangesRequestRemovedCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static BitbucketCloudWebhookPullrequestChangesRequestRemovedChangesRequest
            webhookPullrequestChangesRequestRemovedChangesRequest() {
        return BitbucketCloudWebhookPullrequestChangesRequestRemovedChangesRequestBuilder.builder()
                .date(Instant.parse("2026-01-01T00:00:00Z"))
                .user(CommonCatalogFixtures.webhookAppUser())
                .build();
    }

    static BitbucketCloudWebhookPullrequestChangesRequestRemovedEvent webhookPullrequestChangesRequestRemovedEvent() {
        return BitbucketCloudWebhookPullrequestChangesRequestRemovedEventBuilder.builder()
                .actor(CommonCatalogFixtures.webhookAppUser())
                .pullrequest(CommonCatalogFixtures.webhookPullrequest())
                .repository(CommonCatalogFixtures.webhookRepository())
                .changesRequest(webhookPullrequestChangesRequestRemovedChangesRequest())
                .build();
    }
}
