package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcommentdeleted;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.CommonCatalogFixtures;

final class PullrequestCommentDeletedCatalogFixtures {

    private PullrequestCommentDeletedCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static BitbucketCloudWebhookPullrequestCommentDeletedEvent webhookPullrequestCommentDeletedEvent() {
        return BitbucketCloudWebhookPullrequestCommentDeletedEventBuilder.builder()
                .actor(CommonCatalogFixtures.webhookAppUser())
                .repository(CommonCatalogFixtures.webhookRepository())
                .pullrequest(CommonCatalogFixtures.webhookPullrequest())
                .comment(CommonCatalogFixtures.webhookPullrequestComment())
                .build();
    }
}
