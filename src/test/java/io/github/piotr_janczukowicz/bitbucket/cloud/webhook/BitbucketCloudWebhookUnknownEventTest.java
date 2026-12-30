package io.github.piotr_janczukowicz.bitbucket.cloud.webhook;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.LinkedHashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketCloudWebhookUnknownEventTest {

    @Test
    void constructor_shouldRefuseNull_whenPayloadIsNull() {
        final Throwable thrown = catchThrowable(() -> new BitbucketCloudWebhookUnknownEvent("repo:push", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
    }

    @Test
    void toString_shouldNameTheEventAndThePayloadKeysWithoutValues_whenThePayloadHoldsASecret() {
        final Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("actor", "SECRETVALUE");
        payload.put("repository", Map.of("name", "NESTEDSECRET"));

        final String text = new BitbucketCloudWebhookUnknownEvent("repo:archived", payload).toString();

        assertThat(text)
                .isEqualTo(
                        "BitbucketCloudWebhookUnknownEvent[eventName=repo:archived, payloadKeys=[actor, repository]]")
                .doesNotContain("SECRET");
    }
}
