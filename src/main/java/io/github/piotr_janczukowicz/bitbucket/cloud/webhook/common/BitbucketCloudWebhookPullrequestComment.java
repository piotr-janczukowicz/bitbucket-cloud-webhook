package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record BitbucketCloudWebhookPullrequestComment(
        String type,
        @Nullable Long id,
        @Nullable Instant createdOn,
        @Nullable Instant updatedOn,
        @Nullable BitbucketCloudWebhookPullrequestCommentContent content,
        @Nullable BitbucketCloudWebhookAccount user,
        @Nullable Boolean deleted,
        @Nullable BitbucketCloudWebhookComment parent,
        @Nullable BitbucketCloudWebhookPullrequestCommentInline inline,
        @Nullable BitbucketCloudWebhookPullrequestCommentLinks links,
        @Nullable BitbucketCloudWebhookPullrequest pullrequest,
        @Nullable BitbucketCloudWebhookCommentResolution resolution,
        @Nullable Boolean pending,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties)
        implements BitbucketCloudWebhookComment {
    public BitbucketCloudWebhookPullrequestComment {
        requireNonNull(type, "type");
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
