package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({
    @JsonSubTypes.Type(value = BitbucketCloudWebhookCommit.class, name = "commit"),
    @JsonSubTypes.Type(value = BitbucketCloudWebhookSnippetCommit.class, name = "snippet_commit")
})
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = BitbucketCloudWebhookBaseCommitUnknown.class)
public sealed interface BitbucketCloudWebhookBaseCommit
        permits BitbucketCloudWebhookCommit,
                BitbucketCloudWebhookSnippetCommit,
                BitbucketCloudWebhookBaseCommitUnknown {}
