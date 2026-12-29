package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestupdated;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PullrequestUpdatedCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestUpdatedEventIsCopied() {
        final BitbucketCloudWebhookPullrequestUpdatedEvent fixture =
                PullrequestUpdatedCatalogFixtures.webhookPullrequestUpdatedEvent();

        assertThat(BitbucketCloudWebhookPullrequestUpdatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
