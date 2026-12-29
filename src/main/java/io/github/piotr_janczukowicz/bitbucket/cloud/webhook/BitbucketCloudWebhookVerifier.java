package io.github.piotr_janczukowicz.bitbucket.cloud.webhook;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.webhook.internal.HexSignature;
import io.github.piotr_janczukowicz.webhook.internal.Verdict;
import java.nio.charset.StandardCharsets;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Checks the {@code X-Hub-Signature} header of a delivery: {@code sha256=} and the hex HMAC-SHA256 of the raw body
 * under the secret of the hook. Bitbucket Cloud signs only the deliveries of a hook that has a secret. The signature
 * covers the body alone, neither the event key nor the request id, and carries no time.
 *
 * <p>The verifier is thread-safe.
 */
public final class BitbucketCloudWebhookVerifier {

    static final String SIGNATURE_HEADER = "X-Hub-Signature";

    private static final Logger LOG = LoggerFactory.getLogger(BitbucketCloudWebhookVerifier.class);
    private static final String PREFIX = "sha256=";

    private final HexSignature signature;

    private BitbucketCloudWebhookVerifier(final HexSignature signature) {
        this.signature = signature;
    }

    /**
     * Verifier for deliveries signed with {@code secret}.
     *
     * @param secret the secret of the hook
     * @return the verifier
     * @throws NullPointerException if {@code secret} is {@code null}
     * @throws IllegalArgumentException if {@code secret} is empty
     */
    public static BitbucketCloudWebhookVerifier of(final String secret) {
        return new BitbucketCloudWebhookVerifier(
                HexSignature.of(PREFIX, requireNonNull(secret, "secret").getBytes(StandardCharsets.UTF_8)));
    }

    /**
     * Whether the delivery passes this check.
     *
     * @param header the value of a request header by its name, as Bitbucket documents it, or {@code null} when absent;
     *     the lookup decides whether names compare without regard to case
     * @param body the raw request body, exactly as received
     * @return {@code true} only for a well-formed {@code sha256=<hex>} header that is the signature of the body
     * @throws NullPointerException if an argument is {@code null}
     */
    public boolean isValid(final Function<String, @Nullable String> header, final byte[] body) {
        return verdict(header, body).isAccepted(LOG);
    }

    /**
     * The {@code X-Hub-Signature} header Bitbucket would send for a delivery: {@code sha256=<lowercase hex>}. Useful to
     * test a webhook receiver.
     *
     * @param body the request body
     * @return the signature header
     * @throws NullPointerException if {@code body} is {@code null}
     */
    public String sign(final byte[] body) {
        return signature.sign(body);
    }

    Verdict verdict(final Function<String, @Nullable String> header, final byte[] body) {
        requireNonNull(header, "header");
        return signature.verify(header.apply(SIGNATURE_HEADER), body);
    }
}
