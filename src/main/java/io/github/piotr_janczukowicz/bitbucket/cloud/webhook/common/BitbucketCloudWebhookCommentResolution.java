package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookCommentResolution(
        @Nullable String type,
        @Nullable BitbucketCloudWebhookAccount user,
        @Nullable Instant createdOn,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    public BitbucketCloudWebhookCommentResolution {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
