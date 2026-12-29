package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketCloudWebhookSnippetCommitTest {

    @Test
    void constructor_shouldRefuseNull_whenTypeIsNull() {
        final BitbucketCloudWebhookSnippetCommitBuilder builder = BitbucketCloudWebhookSnippetCommitBuilder.builder(
                        CommonCatalogFixtures.webhookSnippetCommit())
                .type(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketCloudWebhookSnippetCommit value = BitbucketCloudWebhookSnippetCommitBuilder.builder(
                        CommonCatalogFixtures.webhookSnippetCommit())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }
}
