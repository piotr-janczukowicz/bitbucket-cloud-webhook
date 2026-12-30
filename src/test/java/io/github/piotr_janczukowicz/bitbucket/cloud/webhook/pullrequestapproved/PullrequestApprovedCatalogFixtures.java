package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestapproved;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.CommonCatalogFixtures;
import java.time.Instant;

final class PullrequestApprovedCatalogFixtures {

    private PullrequestApprovedCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static BitbucketCloudWebhookPullrequestApprovedApproval webhookPullrequestApprovedApproval() {
        return BitbucketCloudWebhookPullrequestApprovedApprovalBuilder.builder()
                .date(Instant.parse("2026-01-01T00:00:00Z"))
                .user(CommonCatalogFixtures.webhookAppUser())
                .build();
    }

    static BitbucketCloudWebhookPullrequestApprovedEvent webhookPullrequestApprovedEvent() {
        return BitbucketCloudWebhookPullrequestApprovedEventBuilder.builder()
                .actor(CommonCatalogFixtures.webhookAppUser())
                .pullrequest(CommonCatalogFixtures.webhookPullrequest())
                .repository(CommonCatalogFixtures.webhookRepository())
                .approval(webhookPullrequestApprovedApproval())
                .build();
    }
}
