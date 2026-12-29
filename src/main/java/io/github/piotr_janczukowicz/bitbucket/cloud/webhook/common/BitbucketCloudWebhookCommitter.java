package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookCommitter(
        String type,
        @Nullable String raw,
        @Nullable BitbucketCloudWebhookAccount user,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    public BitbucketCloudWebhookCommitter {
        requireNonNull(type, "type");
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
