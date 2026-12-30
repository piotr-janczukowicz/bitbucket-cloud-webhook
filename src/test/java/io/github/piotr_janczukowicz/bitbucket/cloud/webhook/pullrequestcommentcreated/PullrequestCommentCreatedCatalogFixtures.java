package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcommentcreated;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.CommonCatalogFixtures;

final class PullrequestCommentCreatedCatalogFixtures {

    private PullrequestCommentCreatedCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static BitbucketCloudWebhookPullrequestCommentCreatedEvent webhookPullrequestCommentCreatedEvent() {
        return BitbucketCloudWebhookPullrequestCommentCreatedEventBuilder.builder()
                .actor(CommonCatalogFixtures.webhookAppUser())
                .repository(CommonCatalogFixtures.webhookRepository())
                .pullrequest(CommonCatalogFixtures.webhookPullrequest())
                .comment(CommonCatalogFixtures.webhookPullrequestComment())
                .build();
    }
}
