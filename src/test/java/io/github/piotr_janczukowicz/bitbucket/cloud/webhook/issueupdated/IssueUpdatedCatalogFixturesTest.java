package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.issueupdated;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class IssueUpdatedCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueUpdatedChangesIsCopied() {
        final BitbucketCloudWebhookIssueUpdatedChanges fixture =
                IssueUpdatedCatalogFixtures.webhookIssueUpdatedChanges();

        assertThat(BitbucketCloudWebhookIssueUpdatedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueUpdatedChangesStatusIsCopied() {
        final BitbucketCloudWebhookIssueUpdatedChangesStatus fixture =
                IssueUpdatedCatalogFixtures.webhookIssueUpdatedChangesStatus();

        assertThat(BitbucketCloudWebhookIssueUpdatedChangesStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueUpdatedEventIsCopied() {
        final BitbucketCloudWebhookIssueUpdatedEvent fixture = IssueUpdatedCatalogFixtures.webhookIssueUpdatedEvent();

        assertThat(BitbucketCloudWebhookIssueUpdatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
