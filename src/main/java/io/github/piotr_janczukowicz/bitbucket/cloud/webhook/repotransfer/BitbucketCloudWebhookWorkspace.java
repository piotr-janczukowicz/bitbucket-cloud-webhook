package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repotransfer;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookWorkspace(
        String type,
        @Nullable BitbucketCloudWebhookWorkspaceLinks links,
        @Nullable String uuid,
        @Nullable String name,
        @Nullable String slug,
        @Nullable Boolean isPrivate,
        @Nullable Boolean isPersonal,
        @Nullable Boolean enforcedSignedCommits,
        @Nullable Boolean isPrivacyEnforced,
        @Nullable BitbucketCloudWebhookWorkspaceForkingMode forkingMode,
        @Nullable Instant createdOn,
        @Nullable Instant updatedOn,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    public BitbucketCloudWebhookWorkspace {
        requireNonNull(type, "type");
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
