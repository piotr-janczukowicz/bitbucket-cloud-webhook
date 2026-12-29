package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record BitbucketCloudWebhookTeam(
        String type,
        @Nullable BitbucketCloudWebhookTeamLinks links,
        @Nullable Instant createdOn,
        @Nullable String displayName,
        @Nullable String uuid,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties)
        implements BitbucketCloudWebhookAccount {
    public BitbucketCloudWebhookTeam {
        requireNonNull(type, "type");
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
