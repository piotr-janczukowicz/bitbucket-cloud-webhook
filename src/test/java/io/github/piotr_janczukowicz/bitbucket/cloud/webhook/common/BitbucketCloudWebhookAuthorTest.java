package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketCloudWebhookAuthorTest {

    @Test
    void constructor_shouldRefuseNull_whenTypeIsNull() {
        final BitbucketCloudWebhookAuthorBuilder builder = BitbucketCloudWebhookAuthorBuilder.builder(
                        CommonCatalogFixtures.webhookAuthor())
                .type(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketCloudWebhookAuthor value = BitbucketCloudWebhookAuthorBuilder.builder(
                        CommonCatalogFixtures.webhookAuthor())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }
}
