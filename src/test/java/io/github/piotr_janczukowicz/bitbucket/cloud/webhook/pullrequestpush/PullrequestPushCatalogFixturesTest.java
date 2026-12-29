package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestpush;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PullrequestPushCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestPushEventIsCopied() {
        final BitbucketCloudWebhookPullrequestPushEvent fixture =
                PullrequestPushCatalogFixtures.webhookPullrequestPushEvent();

        assertThat(BitbucketCloudWebhookPullrequestPushEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
