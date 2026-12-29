package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcommentcreated;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PullrequestCommentCreatedCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestCommentCreatedEventIsCopied() {
        final BitbucketCloudWebhookPullrequestCommentCreatedEvent fixture =
                PullrequestCommentCreatedCatalogFixtures.webhookPullrequestCommentCreatedEvent();

        assertThat(BitbucketCloudWebhookPullrequestCommentCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
