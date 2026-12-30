package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookSnippetCommitSummary(
        @Nullable String raw,
        @Nullable BitbucketCloudWebhookSnippetCommitSummaryMarkup markup,
        @Nullable String html) {}
