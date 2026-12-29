package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestfulfilled;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PullrequestFulfilledCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestFulfilledEventIsCopied() {
        final BitbucketCloudWebhookPullrequestFulfilledEvent fixture =
                PullrequestFulfilledCatalogFixtures.webhookPullrequestFulfilledEvent();

        assertThat(BitbucketCloudWebhookPullrequestFulfilledEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
