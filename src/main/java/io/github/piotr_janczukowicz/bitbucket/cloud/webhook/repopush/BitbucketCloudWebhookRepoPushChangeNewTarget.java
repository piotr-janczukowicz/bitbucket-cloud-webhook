package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAuthor;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookRepoPushChangeNewTarget(
        @Nullable String type,
        @Nullable String hash,
        @Nullable BitbucketCloudWebhookAuthor author,
        @Nullable String message,
        @Nullable Instant date,
        @Nullable List<BitbucketCloudWebhookRepoPushChangeNewTargetParent> parents,
        @Nullable BitbucketCloudWebhookRepoPushChangeNewTargetLinks links,
        @Nullable BitbucketCloudWebhookRepoPushChangeNewTargetSummary summary) {}
