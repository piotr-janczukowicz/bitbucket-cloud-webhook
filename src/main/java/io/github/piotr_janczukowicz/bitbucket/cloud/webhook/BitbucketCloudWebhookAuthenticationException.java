package io.github.piotr_janczukowicz.bitbucket.cloud.webhook;

import java.io.Serial;

/** A webhook delivery whose signature is missing or wrong, so it does not come from the hook. The body is not read. */
public final class BitbucketCloudWebhookAuthenticationException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 1L;

    /** Creates the exception. */
    BitbucketCloudWebhookAuthenticationException() {
        super("The webhook signature is missing or does not match the body");
    }
}
