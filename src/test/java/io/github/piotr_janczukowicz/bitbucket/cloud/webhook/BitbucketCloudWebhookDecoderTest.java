package io.github.piotr_janczukowicz.bitbucket.cloud.webhook;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush.BitbucketCloudWebhookRepoPushEvent;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.webhook.internal.WebhookDecoding;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class BitbucketCloudWebhookDecoderTest {

    private final BitbucketCloudWebhookDecoder decoder = BitbucketCloudWebhookDecoder.create();

    @Test
    void decode_shouldReadTheRecordOfTheHeader_whenTheEventIsKnown() {
        final byte[] body = bytes("{\"push\":{\"changes\":[]}}");

        final BitbucketCloudWebhookEvent event = decoder.decode("repo:push", body);

        assertThat(event).isInstanceOf(BitbucketCloudWebhookRepoPushEvent.class);
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"repo:archived", "REPO:PUSH"})
    void decode_shouldGiveTheUnknownEvent_whenTheHeaderIsUnknownOrMissing(final String eventHeader) {
        final byte[] body = bytes("{\"a\":1}");

        final BitbucketCloudWebhookEvent event = decoder.decode(eventHeader, body);

        assertThat(event).isEqualTo(new BitbucketCloudWebhookUnknownEvent(eventHeader, Map.of("a", 1)));
    }

    @Test
    void decodeDelivery_shouldKeepTheBodyAndTheReason_whenAKnownRecordDoesNotFit() {
        final byte[] body = bytes("{\"push\":\"many\"}");

        final BitbucketCloudWebhookDelivery delivery = decoder.decodeDelivery("repo:push", body);

        assertSoftly(softly -> {
            softly.assertThat(delivery.event()).isInstanceOf(BitbucketCloudWebhookUnknownEvent.class);
            softly.assertThat(delivery.payload()).isEqualTo(Map.of("push", "many"));
            softly.assertThat(delivery.fallbackReason()).contains("push");
            softly.assertThat(delivery.deliveryId()).isNull();
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "[]", "not json"})
    void decode_shouldRefuse_whenTheBodyIsNotAJsonObject(final String body) {
        final Throwable thrown = catchThrowable(() -> decoder.decode("repo:push", bytes(body)));

        assertThat(thrown).isInstanceOf(BitbucketCloudWebhookDecodeException.class);
    }

    @Test
    void decode_shouldRefuse_whenTheBodyIsLargerThanTheLimit() {
        final byte[] body = new byte[WebhookDecoding.MAX_BODY_BYTES + 1];

        final Throwable thrown = catchThrowable(() -> decoder.decode("repo:push", body));

        assertThat(thrown)
                .isInstanceOf(BitbucketCloudWebhookDecodeException.class)
                .hasMessageContaining("larger than");
    }

    @Test
    void decode_shouldRefuseNull_whenTheBodyIsNull() {
        final Throwable thrown = catchThrowable(() -> decoder.decode("repo:push", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class);
    }

    private static byte[] bytes(final String json) {
        return json.getBytes(StandardCharsets.UTF_8);
    }
}
