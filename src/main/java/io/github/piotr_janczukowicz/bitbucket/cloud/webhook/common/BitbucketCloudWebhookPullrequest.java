package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookPullrequest(
        String type,
        @Nullable BitbucketCloudWebhookPullrequestLinks links,
        @Nullable Long id,
        @Nullable String title,
        @Nullable BitbucketCloudWebhookPullrequestRendered rendered,
        @Nullable BitbucketCloudWebhookPullrequestSummary summary,
        @Nullable BitbucketCloudWebhookPullrequestState state,
        @Nullable BitbucketCloudWebhookAccount author,
        @Nullable BitbucketCloudWebhookPullrequestEndpoint source,
        @Nullable BitbucketCloudWebhookPullrequestEndpoint destination,
        @Nullable BitbucketCloudWebhookPullrequestMergeCommit mergeCommit,
        @Nullable Integer commentCount,
        @Nullable Integer taskCount,
        @Nullable Boolean closeSourceBranch,
        @Nullable BitbucketCloudWebhookAccount closedBy,
        @Nullable String reason,
        @Nullable Instant createdOn,
        @Nullable Instant updatedOn,
        @Nullable Instant closedOn,
        @Nullable List<BitbucketCloudWebhookAccount> reviewers,
        @Nullable List<BitbucketCloudWebhookParticipant> participants,
        @Nullable Boolean draft,
        @Nullable Boolean queued,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    public BitbucketCloudWebhookPullrequest {
        requireNonNull(type, "type");
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
