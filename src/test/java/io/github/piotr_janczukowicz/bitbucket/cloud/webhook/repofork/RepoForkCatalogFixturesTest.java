package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repofork;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RepoForkCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoForkEventIsCopied() {
        final BitbucketCloudWebhookRepoForkEvent fixture = RepoForkCatalogFixtures.webhookRepoForkEvent();

        assertThat(BitbucketCloudWebhookRepoForkEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
