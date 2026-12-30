package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.projectupdated;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectUpdatedCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectUpdatedChangesIsCopied() {
        final BitbucketCloudWebhookProjectUpdatedChanges fixture =
                ProjectUpdatedCatalogFixtures.webhookProjectUpdatedChanges();

        assertThat(BitbucketCloudWebhookProjectUpdatedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectUpdatedChangesDescriptionIsCopied() {
        final BitbucketCloudWebhookProjectUpdatedChangesDescription fixture =
                ProjectUpdatedCatalogFixtures.webhookProjectUpdatedChangesDescription();

        assertThat(BitbucketCloudWebhookProjectUpdatedChangesDescriptionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectUpdatedEventIsCopied() {
        final BitbucketCloudWebhookProjectUpdatedEvent fixture =
                ProjectUpdatedCatalogFixtures.webhookProjectUpdatedEvent();

        assertThat(BitbucketCloudWebhookProjectUpdatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
