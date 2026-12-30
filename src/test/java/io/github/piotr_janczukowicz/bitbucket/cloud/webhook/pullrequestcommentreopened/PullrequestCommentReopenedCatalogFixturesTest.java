package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcommentreopened;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PullrequestCommentReopenedCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestCommentReopenedEventIsCopied() {
        final BitbucketCloudWebhookPullrequestCommentReopenedEvent fixture =
                PullrequestCommentReopenedCatalogFixtures.webhookPullrequestCommentReopenedEvent();

        assertThat(BitbucketCloudWebhookPullrequestCommentReopenedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
