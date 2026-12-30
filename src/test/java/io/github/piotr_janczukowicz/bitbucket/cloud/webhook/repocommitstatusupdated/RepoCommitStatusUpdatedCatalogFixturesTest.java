package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repocommitstatusupdated;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RepoCommitStatusUpdatedCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoCommitStatusUpdatedEventIsCopied() {
        final BitbucketCloudWebhookRepoCommitStatusUpdatedEvent fixture =
                RepoCommitStatusUpdatedCatalogFixtures.webhookRepoCommitStatusUpdatedEvent();

        assertThat(BitbucketCloudWebhookRepoCommitStatusUpdatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
