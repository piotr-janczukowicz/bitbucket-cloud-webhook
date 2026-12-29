package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repotransfer;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketCloudWebhookWorkspaceTest {

    @Test
    void constructor_shouldRefuseNull_whenTypeIsNull() {
        final BitbucketCloudWebhookWorkspaceBuilder builder = BitbucketCloudWebhookWorkspaceBuilder.builder(
                        RepoTransferCatalogFixtures.webhookWorkspace())
                .type(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketCloudWebhookWorkspace value = BitbucketCloudWebhookWorkspaceBuilder.builder(
                        RepoTransferCatalogFixtures.webhookWorkspace())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }
}
