package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookRepository(
        String type,
        @Nullable BitbucketCloudWebhookRepositoryLinks links,
        @Nullable String uuid,
        @Nullable String fullName,
        @Nullable Boolean isPrivate,
        @Nullable BitbucketCloudWebhookRepository parent,
        @Nullable BitbucketCloudWebhookRepositoryScm scm,
        @Nullable BitbucketCloudWebhookAccount owner,
        @Nullable String name,
        @Nullable String description,
        @Nullable Instant createdOn,
        @Nullable Instant updatedOn,
        @Nullable Long size,
        @Nullable String language,
        @Nullable Boolean hasIssues,
        @Nullable Boolean hasWiki,
        @Nullable BitbucketCloudWebhookRepositoryForkPolicy forkPolicy,
        @Nullable Boolean enforcedSignedCommits,
        @Nullable BitbucketCloudWebhookProject project,
        @Nullable BitbucketCloudWebhookBranch mainbranch,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    public BitbucketCloudWebhookRepository {
        requireNonNull(type, "type");
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
