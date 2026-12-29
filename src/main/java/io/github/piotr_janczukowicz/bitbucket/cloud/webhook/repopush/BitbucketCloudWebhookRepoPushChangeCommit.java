package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAuthor;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookRepoPushChangeCommit(
        @Nullable String hash,
        @Nullable String type,
        @Nullable String message,
        @Nullable BitbucketCloudWebhookAuthor author,
        @Nullable BitbucketCloudWebhookRepoPushChangeCommitLinks links,
        @Nullable Instant date,
        @Nullable BitbucketCloudWebhookRepoPushChangeCommitSummary summary,
        @Nullable List<BitbucketCloudWebhookRepoPushChangeCommitParent> parents) {}
