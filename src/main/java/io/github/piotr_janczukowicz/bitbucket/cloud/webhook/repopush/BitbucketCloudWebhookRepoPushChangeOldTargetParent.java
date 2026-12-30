package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookRepoPushChangeOldTargetParent(
        @Nullable String type,
        @Nullable String hash,
        @Nullable BitbucketCloudWebhookRepoPushChangeOldTargetParentLinks links) {}
