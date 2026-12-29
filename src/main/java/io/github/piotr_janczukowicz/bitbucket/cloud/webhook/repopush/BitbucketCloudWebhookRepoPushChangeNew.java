package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookRepoPushChangeNew(
        @Nullable String type,
        @Nullable String name,
        @Nullable BitbucketCloudWebhookRepoPushChangeNewTarget target,
        @Nullable BitbucketCloudWebhookRepoPushChangeNewLinks links,
        @Nullable List<String> mergeStrategies,
        @Nullable List<String> syncStrategies,
        @Nullable String defaultMergeStrategy) {}
