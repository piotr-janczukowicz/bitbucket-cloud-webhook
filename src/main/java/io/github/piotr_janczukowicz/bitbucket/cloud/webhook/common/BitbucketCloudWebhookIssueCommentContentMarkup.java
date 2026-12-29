package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketCloudWebhookIssueCommentContentMarkup {
    MARKDOWN("markdown"),
    CREOLE("creole"),
    PLAINTEXT("plaintext"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<BitbucketCloudWebhookIssueCommentContentMarkup> VALUE_INDEX =
            EnumUtils.index(
                    BitbucketCloudWebhookIssueCommentContentMarkup.class,
                    BitbucketCloudWebhookIssueCommentContentMarkup::value);

    private final String value;

    BitbucketCloudWebhookIssueCommentContentMarkup(final String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    @JsonCreator
    public static BitbucketCloudWebhookIssueCommentContentMarkup of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
