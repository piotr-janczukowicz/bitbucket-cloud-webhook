package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repocommitcommentcreated;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookRepoCommitCommentCreatedCommit(
        @Nullable String hash,
        @Nullable String type,
        @Nullable String message) {}
