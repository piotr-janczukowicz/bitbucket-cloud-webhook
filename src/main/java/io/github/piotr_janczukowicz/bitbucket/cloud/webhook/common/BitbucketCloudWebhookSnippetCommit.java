package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record BitbucketCloudWebhookSnippetCommit(
        String type,
        @Nullable String hash,
        @Nullable Instant date,
        @Nullable BitbucketCloudWebhookAuthor author,
        @Nullable BitbucketCloudWebhookCommitter committer,
        @Nullable String message,
        @Nullable BitbucketCloudWebhookSnippetCommitSummary summary,
        @Nullable List<BitbucketCloudWebhookBaseCommit> parents,
        @Nullable BitbucketCloudWebhookSnippetCommitLinks links,
        @Nullable BitbucketCloudWebhookSnippet snippet,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties)
        implements BitbucketCloudWebhookBaseCommit {
    public BitbucketCloudWebhookSnippetCommit {
        requireNonNull(type, "type");
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
