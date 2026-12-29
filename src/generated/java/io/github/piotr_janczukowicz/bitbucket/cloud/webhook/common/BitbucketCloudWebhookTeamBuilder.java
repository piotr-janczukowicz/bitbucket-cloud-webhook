package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketCloudWebhookTeamBuilder {

    private String type;
    private BitbucketCloudWebhookTeamLinks links;
    private Instant createdOn;
    private String displayName;
    private String uuid;
    private Map<String, Object> additionalProperties;

    private BitbucketCloudWebhookTeamBuilder() {}

    public static BitbucketCloudWebhookTeamBuilder builder() {
        return new BitbucketCloudWebhookTeamBuilder();
    }

    public static BitbucketCloudWebhookTeamBuilder builder(final BitbucketCloudWebhookTeam from) {
        return new BitbucketCloudWebhookTeamBuilder()
                .type(from.type())
                .links(from.links())
                .createdOn(from.createdOn())
                .displayName(from.displayName())
                .uuid(from.uuid())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCloudWebhookTeamBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookTeamBuilder links(final BitbucketCloudWebhookTeamLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCloudWebhookTeamBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketCloudWebhookTeamBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public BitbucketCloudWebhookTeamBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketCloudWebhookTeamBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCloudWebhookTeam build() {
        return new BitbucketCloudWebhookTeam(type, links, createdOn, displayName, uuid, additionalProperties);
    }
}
