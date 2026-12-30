package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcommentresolved;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.CommonCatalogFixtures;

final class PullrequestCommentResolvedCatalogFixtures {

    private PullrequestCommentResolvedCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static BitbucketCloudWebhookPullrequestCommentResolvedEvent webhookPullrequestCommentResolvedEvent() {
        return BitbucketCloudWebhookPullrequestCommentResolvedEventBuilder.builder()
                .actor(CommonCatalogFixtures.webhookAppUser())
                .repository(CommonCatalogFixtures.webhookRepository())
                .pullrequest(CommonCatalogFixtures.webhookPullrequest())
                .comment(CommonCatalogFixtures.webhookPullrequestComment())
                .build();
    }
}
