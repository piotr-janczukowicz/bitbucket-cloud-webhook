package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestunapproved;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.CommonCatalogFixtures;
import java.time.Instant;

final class PullrequestUnapprovedCatalogFixtures {

    private PullrequestUnapprovedCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static BitbucketCloudWebhookPullrequestUnapprovedApproval webhookPullrequestUnapprovedApproval() {
        return BitbucketCloudWebhookPullrequestUnapprovedApprovalBuilder.builder()
                .date(Instant.parse("2026-01-01T00:00:00Z"))
                .user(CommonCatalogFixtures.webhookAppUser())
                .build();
    }

    static BitbucketCloudWebhookPullrequestUnapprovedEvent webhookPullrequestUnapprovedEvent() {
        return BitbucketCloudWebhookPullrequestUnapprovedEventBuilder.builder()
                .actor(CommonCatalogFixtures.webhookAppUser())
                .pullrequest(CommonCatalogFixtures.webhookPullrequest())
                .repository(CommonCatalogFixtures.webhookRepository())
                .approval(webhookPullrequestUnapprovedApproval())
                .build();
    }
}
