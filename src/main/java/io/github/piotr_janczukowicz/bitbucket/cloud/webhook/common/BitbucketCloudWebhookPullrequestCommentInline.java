package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookPullrequestCommentInline(
        @Nullable Integer from,
        @Nullable Integer to,
        @Nullable Integer startFrom,
        @Nullable Integer startTo,
        String path) {
    public BitbucketCloudWebhookPullrequestCommentInline {
        requireNonNull(path, "path");
    }
}
