package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketCloudWebhookCommitTest {

    @Test
    void constructor_shouldRefuseNull_whenTypeIsNull() {
        final BitbucketCloudWebhookCommitBuilder builder = BitbucketCloudWebhookCommitBuilder.builder(
                        CommonCatalogFixtures.webhookCommit())
                .type(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketCloudWebhookCommit value = BitbucketCloudWebhookCommitBuilder.builder(
                        CommonCatalogFixtures.webhookCommit())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }
}
