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
public record BitbucketCloudWebhookProject(
        String type,
        @Nullable BitbucketCloudWebhookProjectLinks links,
        @Nullable String uuid,
        @Nullable String key,
        @Nullable BitbucketCloudWebhookTeam owner,
        @Nullable String name,
        @Nullable String description,
        @Nullable Boolean isPrivate,
        @Nullable Instant createdOn,
        @Nullable Instant updatedOn,
        @Nullable Boolean hasPubliclyVisibleRepos,
        @Nullable Boolean enforcedSignedCommits,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    public BitbucketCloudWebhookProject {
        requireNonNull(type, "type");
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
