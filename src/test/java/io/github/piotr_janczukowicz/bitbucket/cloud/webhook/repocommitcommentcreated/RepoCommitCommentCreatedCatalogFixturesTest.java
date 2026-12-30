package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repocommitcommentcreated;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RepoCommitCommentCreatedCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoCommitCommentCreatedCommitIsCopied() {
        final BitbucketCloudWebhookRepoCommitCommentCreatedCommit fixture =
                RepoCommitCommentCreatedCatalogFixtures.webhookRepoCommitCommentCreatedCommit();

        assertThat(BitbucketCloudWebhookRepoCommitCommentCreatedCommitBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoCommitCommentCreatedEventIsCopied() {
        final BitbucketCloudWebhookRepoCommitCommentCreatedEvent fixture =
                RepoCommitCommentCreatedCatalogFixtures.webhookRepoCommitCommentCreatedEvent();

        assertThat(BitbucketCloudWebhookRepoCommitCommentCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
