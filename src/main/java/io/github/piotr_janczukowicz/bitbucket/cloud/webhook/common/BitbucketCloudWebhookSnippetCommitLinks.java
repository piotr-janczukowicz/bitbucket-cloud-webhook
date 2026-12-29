package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookSnippetCommitLinks(
        @Nullable BitbucketCloudWebhookSnippetCommitLinksSelf self,
        @Nullable BitbucketCloudWebhookSnippetCommitLinksHtml html,
        @Nullable BitbucketCloudWebhookSnippetCommitLinksDiff diff) {}
