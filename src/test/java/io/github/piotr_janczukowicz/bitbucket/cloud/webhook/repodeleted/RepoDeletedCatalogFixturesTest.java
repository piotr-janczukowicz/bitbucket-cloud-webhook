package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repodeleted;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RepoDeletedCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoDeletedEventIsCopied() {
        final BitbucketCloudWebhookRepoDeletedEvent fixture = RepoDeletedCatalogFixtures.webhookRepoDeletedEvent();

        assertThat(BitbucketCloudWebhookRepoDeletedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
