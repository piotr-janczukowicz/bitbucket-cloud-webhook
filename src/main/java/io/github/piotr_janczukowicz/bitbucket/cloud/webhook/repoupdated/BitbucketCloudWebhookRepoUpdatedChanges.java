package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repoupdated;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookRepoUpdatedChanges(
        @Nullable BitbucketCloudWebhookRepoUpdatedChangesName name,
        @Nullable BitbucketCloudWebhookRepoUpdatedChangesWebsite website,
        @Nullable BitbucketCloudWebhookRepoUpdatedChangesLanguage language,
        @Nullable BitbucketCloudWebhookRepoUpdatedChangesLinks links,
        @Nullable BitbucketCloudWebhookRepoUpdatedChangesDescription description,
        @Nullable BitbucketCloudWebhookRepoUpdatedChangesFullName fullName) {}
