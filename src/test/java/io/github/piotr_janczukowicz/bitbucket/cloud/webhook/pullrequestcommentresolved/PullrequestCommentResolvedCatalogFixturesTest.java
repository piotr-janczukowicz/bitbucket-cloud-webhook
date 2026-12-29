package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcommentresolved;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PullrequestCommentResolvedCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestCommentResolvedEventIsCopied() {
        final BitbucketCloudWebhookPullrequestCommentResolvedEvent fixture =
                PullrequestCommentResolvedCatalogFixtures.webhookPullrequestCommentResolvedEvent();

        assertThat(BitbucketCloudWebhookPullrequestCommentResolvedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
