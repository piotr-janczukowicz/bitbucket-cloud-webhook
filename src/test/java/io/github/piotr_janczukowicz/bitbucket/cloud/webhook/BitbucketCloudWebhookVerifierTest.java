package io.github.piotr_janczukowicz.bitbucket.cloud.webhook;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.webhook.testsupport.AbstractWebhookVerifierTest;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketCloudWebhookVerifierTest extends AbstractWebhookVerifierTest<BitbucketCloudWebhookVerifier> {

    private static final String SECRET = "It's a Secret to Everybody";
    private static final byte[] BODY = "Hello, World!".getBytes(StandardCharsets.UTF_8);
    private static final String SIGNATURE = "sha256=757107ea0eb2509fc211221cce984b8a37570b6d7586c22c46f4379c8b043e17";

    private final BitbucketCloudWebhookVerifier verifier = BitbucketCloudWebhookVerifier.of(SECRET);

    @Override
    protected BitbucketCloudWebhookVerifier verifier() {
        return verifier;
    }

    @Override
    protected BitbucketCloudWebhookVerifier otherVerifier() {
        return BitbucketCloudWebhookVerifier.of("another secret");
    }

    @Override
    protected Map<String, String> headers() {
        final Map<String, String> headers = new HashMap<>();
        headers.put(BitbucketCloudWebhookVerifier.SIGNATURE_HEADER, SIGNATURE);
        return headers;
    }

    @Override
    protected byte[] body() {
        return BODY.clone();
    }

    @Override
    protected boolean isValid(
            final BitbucketCloudWebhookVerifier verifier,
            final @Nullable Function<String, @Nullable String> header,
            final byte @Nullable [] body) {
        return verifier.isValid(header, body);
    }

    @Override
    protected void ofNullSecret() {
        BitbucketCloudWebhookVerifier.of(null);
    }

    @Override
    protected String secretName() {
        return "secret";
    }

    @Test
    void sign_shouldGiveTheHeaderOfTheBody_whenTheSecretIsKnown() {
        final String signature = verifier.sign(BODY);

        assertThat(signature).isEqualTo(SIGNATURE);
    }

    @Test
    void isValid_shouldRefuse_whenTheBodyWasChangedAfterItWasSigned() {
        final Map<String, String> headers = headers();
        final byte[] changed = "Hello, World?".getBytes(StandardCharsets.UTF_8);

        final boolean valid = verifier.isValid(headers::get, changed);

        assertThat(valid).isFalse();
    }
}
