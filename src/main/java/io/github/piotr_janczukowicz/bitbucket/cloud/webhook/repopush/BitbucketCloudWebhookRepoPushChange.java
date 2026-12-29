package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookRepoPushChange(
        @JsonProperty("new") @Nullable BitbucketCloudWebhookRepoPushChangeNew newValue,
        @Nullable BitbucketCloudWebhookRepoPushChangeOld old,
        @Nullable BitbucketCloudWebhookRepoPushChangeLinks links,
        @Nullable Boolean created,
        @Nullable Boolean forced,
        @Nullable Boolean closed,
        @Nullable List<BitbucketCloudWebhookRepoPushChangeCommit> commits,
        @Nullable Boolean truncated) {}
