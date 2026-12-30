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
public record BitbucketCloudWebhookCommitstatus(
        String type,
        @Nullable BitbucketCloudWebhookCommitstatusLinks links,
        String key,
        @Nullable String refname,
        @Nullable String url,
        BitbucketCloudWebhookCommitstatusState state,
        @Nullable String name,
        @Nullable String description,
        @Nullable Instant createdOn,
        @Nullable Instant updatedOn,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    public BitbucketCloudWebhookCommitstatus {
        requireNonNull(type, "type");
        requireNonNull(key, "key");
        requireNonNull(state, "state");
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
