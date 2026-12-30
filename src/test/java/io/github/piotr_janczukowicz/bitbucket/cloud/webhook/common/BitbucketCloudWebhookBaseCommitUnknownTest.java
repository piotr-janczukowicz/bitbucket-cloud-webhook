package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketCloudWebhookBaseCommitUnknownTest {

    @Test
    void toString_shouldNameTheKeysAndNoValue_whenTheBodyHoldsValues() {
        final BitbucketCloudWebhookBaseCommitUnknown unknown =
                new BitbucketCloudWebhookBaseCommitUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("BitbucketCloudWebhookBaseCommitUnknown[propertyKeys=[key]]");
    }
}
