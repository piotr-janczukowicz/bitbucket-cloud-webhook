package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookIssueCommentLinks(
        @Nullable BitbucketCloudWebhookIssueCommentLinksSelf self,
        @Nullable BitbucketCloudWebhookIssueCommentLinksHtml html,
        @Nullable BitbucketCloudWebhookIssueCommentLinksCode code) {}
