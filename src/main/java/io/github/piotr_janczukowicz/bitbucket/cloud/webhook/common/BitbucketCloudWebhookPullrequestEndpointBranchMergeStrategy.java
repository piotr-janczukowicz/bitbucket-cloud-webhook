package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketCloudWebhookPullrequestEndpointBranchMergeStrategy {
    MERGE_COMMIT("merge_commit"),
    SQUASH("squash"),
    FAST_FORWARD("fast_forward"),
    SQUASH_FAST_FORWARD("squash_fast_forward"),
    REBASE_FAST_FORWARD("rebase_fast_forward"),
    REBASE_MERGE("rebase_merge"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<BitbucketCloudWebhookPullrequestEndpointBranchMergeStrategy> VALUE_INDEX =
            EnumUtils.index(
                    BitbucketCloudWebhookPullrequestEndpointBranchMergeStrategy.class,
                    BitbucketCloudWebhookPullrequestEndpointBranchMergeStrategy::value);

    private final String value;

    BitbucketCloudWebhookPullrequestEndpointBranchMergeStrategy(final String value) {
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
    public static BitbucketCloudWebhookPullrequestEndpointBranchMergeStrategy of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
