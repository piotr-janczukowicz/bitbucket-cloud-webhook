package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcommentupdated;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PullrequestCommentUpdatedCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestCommentUpdatedEventIsCopied() {
        final BitbucketCloudWebhookPullrequestCommentUpdatedEvent fixture =
                PullrequestCommentUpdatedCatalogFixtures.webhookPullrequestCommentUpdatedEvent();

        assertThat(BitbucketCloudWebhookPullrequestCommentUpdatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
