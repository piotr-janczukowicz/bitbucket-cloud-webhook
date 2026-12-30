package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookTeamLinks(
        @Nullable BitbucketCloudWebhookLink avatar,
        @Nullable BitbucketCloudWebhookLink self,
        @Nullable BitbucketCloudWebhookLink html,
        @Nullable BitbucketCloudWebhookLink members,
        @Nullable BitbucketCloudWebhookLink projects,
        @Nullable BitbucketCloudWebhookLink repositories,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    public BitbucketCloudWebhookTeamLinks {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
