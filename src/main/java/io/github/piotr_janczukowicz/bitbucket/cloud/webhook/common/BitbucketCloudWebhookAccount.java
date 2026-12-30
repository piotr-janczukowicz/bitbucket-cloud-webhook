package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({
    @JsonSubTypes.Type(value = BitbucketCloudWebhookAppUser.class, name = "app_user"),
    @JsonSubTypes.Type(value = BitbucketCloudWebhookTeam.class, name = "team"),
    @JsonSubTypes.Type(value = BitbucketCloudWebhookUser.class, name = "user")
})
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = BitbucketCloudWebhookAccountUnknown.class)
public sealed interface BitbucketCloudWebhookAccount
        permits BitbucketCloudWebhookAppUser,
                BitbucketCloudWebhookTeam,
                BitbucketCloudWebhookUser,
                BitbucketCloudWebhookAccountUnknown {}
