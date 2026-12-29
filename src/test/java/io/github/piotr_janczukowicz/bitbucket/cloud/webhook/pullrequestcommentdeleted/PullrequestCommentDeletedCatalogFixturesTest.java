package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcommentdeleted;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PullrequestCommentDeletedCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestCommentDeletedEventIsCopied() {
        final BitbucketCloudWebhookPullrequestCommentDeletedEvent fixture =
                PullrequestCommentDeletedCatalogFixtures.webhookPullrequestCommentDeletedEvent();

        assertThat(BitbucketCloudWebhookPullrequestCommentDeletedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
