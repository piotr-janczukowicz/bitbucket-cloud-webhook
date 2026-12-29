package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookPullrequestRenderedDescription(
        @Nullable String raw,
        @Nullable BitbucketCloudWebhookPullrequestRenderedDescriptionMarkup markup,
        @Nullable String html,
        @Nullable String type) {}
