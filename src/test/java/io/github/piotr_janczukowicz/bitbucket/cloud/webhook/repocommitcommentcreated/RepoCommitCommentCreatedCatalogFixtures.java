package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repocommitcommentcreated;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.CommonCatalogFixtures;

final class RepoCommitCommentCreatedCatalogFixtures {

    private RepoCommitCommentCreatedCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static BitbucketCloudWebhookRepoCommitCommentCreatedCommit webhookRepoCommitCommentCreatedCommit() {
        return BitbucketCloudWebhookRepoCommitCommentCreatedCommitBuilder.builder()
                .hash("hash")
                .type("type")
                .message("message")
                .build();
    }

    static BitbucketCloudWebhookRepoCommitCommentCreatedEvent webhookRepoCommitCommentCreatedEvent() {
        return BitbucketCloudWebhookRepoCommitCommentCreatedEventBuilder.builder()
                .actor(CommonCatalogFixtures.webhookAppUser())
                .comment(CommonCatalogFixtures.webhookCommitComment())
                .repository(CommonCatalogFixtures.webhookRepository())
                .commit(webhookRepoCommitCommentCreatedCommit())
                .build();
    }
}
