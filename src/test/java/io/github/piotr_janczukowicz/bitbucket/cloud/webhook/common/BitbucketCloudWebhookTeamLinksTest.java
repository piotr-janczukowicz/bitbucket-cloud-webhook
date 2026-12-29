package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketCloudWebhookTeamLinksTest {

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketCloudWebhookTeamLinks value = BitbucketCloudWebhookTeamLinksBuilder.builder(
                        CommonCatalogFixtures.webhookTeamLinks())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }
}
