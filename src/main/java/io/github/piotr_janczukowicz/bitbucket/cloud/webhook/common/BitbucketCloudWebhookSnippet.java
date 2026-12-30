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
public record BitbucketCloudWebhookSnippet(
        String type,
        @Nullable Long id,
        @Nullable String title,
        @Nullable BitbucketCloudWebhookSnippetScm scm,
        @Nullable Instant createdOn,
        @Nullable Instant updatedOn,
        @Nullable BitbucketCloudWebhookAccount owner,
        @Nullable BitbucketCloudWebhookAccount creator,
        @Nullable Boolean isPrivate,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    public BitbucketCloudWebhookSnippet {
        requireNonNull(type, "type");
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
