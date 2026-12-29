package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.issuecommentcreated;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class IssueCommentCreatedCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueCommentCreatedEventIsCopied() {
        final BitbucketCloudWebhookIssueCommentCreatedEvent fixture =
                IssueCommentCreatedCatalogFixtures.webhookIssueCommentCreatedEvent();

        assertThat(BitbucketCloudWebhookIssueCommentCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
