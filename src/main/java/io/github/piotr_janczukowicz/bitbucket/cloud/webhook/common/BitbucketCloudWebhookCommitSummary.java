package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookCommitSummary(
        @Nullable String raw,
        @Nullable BitbucketCloudWebhookCommitSummaryMarkup markup,
        @Nullable String html) {}
