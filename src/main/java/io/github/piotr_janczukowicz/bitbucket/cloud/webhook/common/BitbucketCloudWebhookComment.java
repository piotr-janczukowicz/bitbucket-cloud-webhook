package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({
    @JsonSubTypes.Type(value = BitbucketCloudWebhookCommitComment.class, name = "commit_comment"),
    @JsonSubTypes.Type(value = BitbucketCloudWebhookIssueComment.class, name = "issue_comment"),
    @JsonSubTypes.Type(value = BitbucketCloudWebhookPullrequestComment.class, name = "pullrequest_comment")
})
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = BitbucketCloudWebhookCommentUnknown.class)
public sealed interface BitbucketCloudWebhookComment
        permits BitbucketCloudWebhookCommitComment,
                BitbucketCloudWebhookIssueComment,
                BitbucketCloudWebhookPullrequestComment,
                BitbucketCloudWebhookCommentUnknown {}
