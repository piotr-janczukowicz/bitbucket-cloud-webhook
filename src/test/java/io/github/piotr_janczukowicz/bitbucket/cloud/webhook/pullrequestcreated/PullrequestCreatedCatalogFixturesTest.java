package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcreated;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PullrequestCreatedCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestCreatedEventIsCopied() {
        final BitbucketCloudWebhookPullrequestCreatedEvent fixture =
                PullrequestCreatedCatalogFixtures.webhookPullrequestCreatedEvent();

        assertThat(BitbucketCloudWebhookPullrequestCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
