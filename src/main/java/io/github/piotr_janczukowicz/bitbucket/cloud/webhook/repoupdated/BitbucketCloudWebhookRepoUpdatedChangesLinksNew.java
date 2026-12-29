package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repoupdated;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookRepoUpdatedChangesLinksNew(
        @Nullable BitbucketCloudWebhookRepoUpdatedChangesLinksNewAvatar avatar,
        @Nullable BitbucketCloudWebhookRepoUpdatedChangesLinksNewSelf self,
        @Nullable BitbucketCloudWebhookRepoUpdatedChangesLinksNewHtml html) {}
