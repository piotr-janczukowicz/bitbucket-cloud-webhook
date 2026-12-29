package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repocreated;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RepoCreatedCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoCreatedEventIsCopied() {
        final BitbucketCloudWebhookRepoCreatedEvent fixture = RepoCreatedCatalogFixtures.webhookRepoCreatedEvent();

        assertThat(BitbucketCloudWebhookRepoCreatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
