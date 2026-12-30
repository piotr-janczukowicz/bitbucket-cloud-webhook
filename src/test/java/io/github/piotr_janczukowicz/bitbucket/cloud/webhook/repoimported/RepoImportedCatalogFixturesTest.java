package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repoimported;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RepoImportedCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoImportedEventIsCopied() {
        final BitbucketCloudWebhookRepoImportedEvent fixture = RepoImportedCatalogFixtures.webhookRepoImportedEvent();

        assertThat(BitbucketCloudWebhookRepoImportedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
