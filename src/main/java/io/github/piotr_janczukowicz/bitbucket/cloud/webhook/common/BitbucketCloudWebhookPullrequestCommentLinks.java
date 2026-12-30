package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookPullrequestCommentLinks(
        @Nullable BitbucketCloudWebhookPullrequestCommentLinksSelf self,
        @Nullable BitbucketCloudWebhookPullrequestCommentLinksHtml html,
        @Nullable BitbucketCloudWebhookPullrequestCommentLinksCode code) {}
