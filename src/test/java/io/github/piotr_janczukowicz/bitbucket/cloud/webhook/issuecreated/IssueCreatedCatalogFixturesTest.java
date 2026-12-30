package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.issuecreated;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class IssueCreatedCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueCreatedEventIsCopied() {
        final BitbucketCloudWebhookIssueCreatedEvent fixture = IssueCreatedCatalogFixtures.webhookIssueCreatedEvent();

        assertThat(BitbucketCloudWebhookIssueCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
