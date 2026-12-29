package io.github.piotr_janczukowicz.bitbucket.cloud.webhook;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.LinkedHashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketCloudWebhookDeliveryTest {

    @Test
    void constructor_shouldRefuseNull_whenEventIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new BitbucketCloudWebhookDelivery("repo:push", null, null, Map.of(), null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("event");
    }

    @Test
    void constructor_shouldRefuseNull_whenPayloadIsNull() {
        final BitbucketCloudWebhookEvent event = new BitbucketCloudWebhookUnknownEvent(null, Map.of());

        final Throwable thrown =
                catchThrowable(() -> new BitbucketCloudWebhookDelivery("repo:push", null, event, null, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
    }

    @Test
    void toString_shouldNameTheEventAndThePayloadKeysWithoutValues_whenThePayloadHoldsASecret() {
        final Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("actor", "SECRETVALUE");
        payload.put("repository", Map.of("name", "NESTEDSECRET"));
        final BitbucketCloudWebhookEvent event = new BitbucketCloudWebhookUnknownEvent("repo:push", payload);

        final String text = new BitbucketCloudWebhookDelivery("repo:push", "id-1", event, payload, null).toString();

        assertThat(text)
                .isEqualTo("BitbucketCloudWebhookDelivery[eventName=repo:push, payloadKeys=[actor, repository]]")
                .doesNotContain("SECRET");
    }
}
