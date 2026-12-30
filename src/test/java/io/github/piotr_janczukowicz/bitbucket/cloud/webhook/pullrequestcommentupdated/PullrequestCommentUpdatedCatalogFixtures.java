package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcommentupdated;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.CommonCatalogFixtures;

final class PullrequestCommentUpdatedCatalogFixtures {

    private PullrequestCommentUpdatedCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static BitbucketCloudWebhookPullrequestCommentUpdatedEvent webhookPullrequestCommentUpdatedEvent() {
        return BitbucketCloudWebhookPullrequestCommentUpdatedEventBuilder.builder()
                .actor(CommonCatalogFixtures.webhookAppUser())
                .repository(CommonCatalogFixtures.webhookRepository())
                .pullrequest(CommonCatalogFixtures.webhookPullrequest())
                .comment(CommonCatalogFixtures.webhookPullrequestComment())
                .build();
    }
}
