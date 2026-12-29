package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookBranch(
        @Nullable String type,
        @Nullable BitbucketCloudWebhookBranchLinks links,
        @Nullable String name,
        @Nullable BitbucketCloudWebhookCommit target,
        @Nullable List<BitbucketCloudWebhookBranchMergeStrategy> mergeStrategies,
        @Nullable String defaultMergeStrategy,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    public BitbucketCloudWebhookBranch {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
