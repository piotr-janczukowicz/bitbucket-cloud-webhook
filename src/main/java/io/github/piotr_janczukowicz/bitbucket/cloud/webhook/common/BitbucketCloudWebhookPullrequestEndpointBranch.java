package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookPullrequestEndpointBranch(
        @Nullable String name,
        @Nullable List<BitbucketCloudWebhookPullrequestEndpointBranchMergeStrategy> mergeStrategies,
        @Nullable String defaultMergeStrategy,
        @Nullable List<String> syncStrategies) {}
