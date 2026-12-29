package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcommentreopened;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.CommonCatalogFixtures;

final class PullrequestCommentReopenedCatalogFixtures {

    private PullrequestCommentReopenedCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static BitbucketCloudWebhookPullrequestCommentReopenedEvent webhookPullrequestCommentReopenedEvent() {
        return BitbucketCloudWebhookPullrequestCommentReopenedEventBuilder.builder()
                .actor(CommonCatalogFixtures.webhookAppUser())
                .repository(CommonCatalogFixtures.webhookRepository())
                .pullrequest(CommonCatalogFixtures.webhookPullrequest())
                .comment(CommonCatalogFixtures.webhookPullrequestComment())
                .build();
    }
}
