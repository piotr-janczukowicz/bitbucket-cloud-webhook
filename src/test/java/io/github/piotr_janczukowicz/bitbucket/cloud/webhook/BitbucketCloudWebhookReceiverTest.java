package io.github.piotr_janczukowicz.bitbucket.cloud.webhook;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush.BitbucketCloudWebhookRepoPushEvent;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import io.github.piotr_janczukowicz.webhook.internal.WebhookDecoding;
import io.github.piotr_janczukowicz.webhook.testsupport.AbstractWebhookReceiverTest;
import io.github.piotr_janczukowicz.webhook.testsupport.WebhookDeliveryView;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketCloudWebhookReceiverTest
        extends AbstractWebhookReceiverTest<BitbucketCloudWebhookReceiver, BitbucketCloudWebhookVerifier> {

    private static final String SECRET = "It's a Secret to Everybody";
    private static final byte[] BODY =
            FileUtils.readBytes(BitbucketCloudWebhookReceiverTest.class, "repopush/webhook-repo-push-event.json");

    @Override
    protected BitbucketCloudWebhookReceiver receiver(final List<BitbucketCloudWebhookVerifier> verifiers) {
        return BitbucketCloudWebhookReceiver.of(verifiers);
    }

    @Override
    protected BitbucketCloudWebhookVerifier verifier() {
        return BitbucketCloudWebhookVerifier.of(SECRET);
    }

    @Override
    protected BitbucketCloudWebhookVerifier otherVerifier() {
        return BitbucketCloudWebhookVerifier.of("another secret");
    }

    @Override
    protected Map<String, String> signed(final byte[] body) {
        return headers(eventName(), body);
    }

    @Override
    protected Object receive(
            final BitbucketCloudWebhookReceiver receiver,
            final @Nullable Function<String, @Nullable String> header,
            final byte @Nullable [] body) {
        return receiver.receive(header, body);
    }

    @Override
    protected WebhookDeliveryView receiveDelivery(
            final BitbucketCloudWebhookReceiver receiver,
            final Function<String, @Nullable String> header,
            final byte[] body) {
        final BitbucketCloudWebhookDelivery delivery = receiver.receiveDelivery(header, body);
        return new WebhookDeliveryView(
                delivery.eventName(),
                delivery.deliveryId(),
                delivery.event(),
                delivery.payload(),
                delivery.fallbackReason());
    }

    @Override
    protected byte[] body() {
        return BODY.clone();
    }

    @Override
    protected String eventName() {
        return "repo:push";
    }

    @Override
    protected String deliveryId() {
        return "9b1e5c4e-7a2f-4f3b-9c1d-2a8f0d6b3e11";
    }

    @Override
    protected Class<?> eventType() {
        return BitbucketCloudWebhookRepoPushEvent.class;
    }

    @Override
    protected Class<? extends RuntimeException> authenticationException() {
        return BitbucketCloudWebhookAuthenticationException.class;
    }

    @Override
    protected Class<? extends RuntimeException> decodeException() {
        return BitbucketCloudWebhookDecodeException.class;
    }

    @Override
    protected int maxBodyBytes() {
        return WebhookDecoding.MAX_BODY_BYTES;
    }

    private Map<String, String> headers(final String event, final byte[] body) {
        final Map<String, String> headers = new HashMap<>();
        headers.put(BitbucketCloudWebhookReceiver.EVENT_HEADER, event);
        headers.put(BitbucketCloudWebhookReceiver.REQUEST_ID_HEADER, deliveryId());
        headers.put(BitbucketCloudWebhookVerifier.SIGNATURE_HEADER, verifier().sign(body));
        return headers;
    }

    @Test
    void receive_shouldDecodeTheEvent_whenTheSignatureMatches() {
        final BitbucketCloudWebhookReceiver receiver = BitbucketCloudWebhookReceiver.of(SECRET);
        final Map<String, String> headers = signed(BODY);

        final BitbucketCloudWebhookEvent event = receiver.receive(headers::get, BODY);

        assertThat(event).isInstanceOf(BitbucketCloudWebhookRepoPushEvent.class);
    }

    @Test
    void receive_shouldRefuse_whenTheSignatureIsWrong() {
        final BitbucketCloudWebhookReceiver receiver = BitbucketCloudWebhookReceiver.of("another secret");
        final Map<String, String> headers = signed(BODY);

        final Throwable thrown = catchThrowable(() -> receiver.receive(headers::get, BODY));

        assertThat(thrown).isInstanceOf(BitbucketCloudWebhookAuthenticationException.class);
    }

    @Test
    void receive_shouldGiveTheUnknownEvent_whenTheKeyIsNotListed() {
        final BitbucketCloudWebhookReceiver receiver = BitbucketCloudWebhookReceiver.of(SECRET);
        final Map<String, String> headers = headers("repo:archived", BODY);

        final BitbucketCloudWebhookEvent event = receiver.receive(headers::get, BODY);

        assertThat(event)
                .isInstanceOfSatisfying(
                        BitbucketCloudWebhookUnknownEvent.class,
                        unknown -> assertSoftly(softly -> {
                            softly.assertThat(unknown.eventName()).isEqualTo("repo:archived");
                            softly.assertThat(unknown.payload()).containsKey("push");
                        }));
    }

    @Test
    void receive_shouldDecodeTheBody_whenItIsReadFromAStream() throws IOException {
        final BitbucketCloudWebhookReceiver receiver = BitbucketCloudWebhookReceiver.of(SECRET);
        final Map<String, String> headers = signed(BODY);
        final BitbucketCloudWebhookEvent expected = receiver.receive(headers::get, BODY);

        final BitbucketCloudWebhookEvent event = receiver.receive(headers::get, new ByteArrayInputStream(BODY));

        assertThat(event).isEqualTo(expected);
    }

    @Test
    void receiveDelivery_shouldKeepTheRequestId_whenTheBodyIsReadFromAStream() throws IOException {
        final BitbucketCloudWebhookReceiver receiver = BitbucketCloudWebhookReceiver.of(SECRET);
        final Map<String, String> headers = signed(BODY);

        final BitbucketCloudWebhookDelivery delivery =
                receiver.receiveDelivery(headers::get, new ByteArrayInputStream(BODY));

        assertThat(delivery.deliveryId()).isEqualTo(deliveryId());
    }

    @Test
    void receive_shouldRefuseTheBody_whenTheStreamIsLargerThanTheLimit() {
        final BitbucketCloudWebhookReceiver receiver = BitbucketCloudWebhookReceiver.of(SECRET);
        final Map<String, String> headers = signed(BODY);
        final InputStream body = new ByteArrayInputStream(new byte[WebhookDecoding.MAX_BODY_BYTES + 1]);

        final Throwable thrown = catchThrowable(() -> receiver.receive(headers::get, body));

        assertThat(thrown)
                .isInstanceOf(BitbucketCloudWebhookDecodeException.class)
                .hasMessageContaining("larger than");
    }
}
