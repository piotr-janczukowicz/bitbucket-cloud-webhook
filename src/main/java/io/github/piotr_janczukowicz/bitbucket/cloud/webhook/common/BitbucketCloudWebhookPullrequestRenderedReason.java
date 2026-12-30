package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookPullrequestRenderedReason(
        @Nullable String raw,
        @Nullable BitbucketCloudWebhookPullrequestRenderedReasonMarkup markup,
        @Nullable String html) {}
