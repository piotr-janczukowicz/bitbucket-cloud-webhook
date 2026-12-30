package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repocommitstatuscreated;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RepoCommitStatusCreatedCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoCommitStatusCreatedEventIsCopied() {
        final BitbucketCloudWebhookRepoCommitStatusCreatedEvent fixture =
                RepoCommitStatusCreatedCatalogFixtures.webhookRepoCommitStatusCreatedEvent();

        assertThat(BitbucketCloudWebhookRepoCommitStatusCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
