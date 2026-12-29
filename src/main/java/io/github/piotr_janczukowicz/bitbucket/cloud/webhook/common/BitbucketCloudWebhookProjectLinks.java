package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookProjectLinks(
        @Nullable BitbucketCloudWebhookProjectLinksHtml html,
        @Nullable BitbucketCloudWebhookProjectLinksAvatar avatar,
        @Nullable BitbucketCloudWebhookProjectLinksSelf self) {}
