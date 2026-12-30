package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestrejected;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PullrequestRejectedCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestRejectedEventIsCopied() {
        final BitbucketCloudWebhookPullrequestRejectedEvent fixture =
                PullrequestRejectedCatalogFixtures.webhookPullrequestRejectedEvent();

        assertThat(BitbucketCloudWebhookPullrequestRejectedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
