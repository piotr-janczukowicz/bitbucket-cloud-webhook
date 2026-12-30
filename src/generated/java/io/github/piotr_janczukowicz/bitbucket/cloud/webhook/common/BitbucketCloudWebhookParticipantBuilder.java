package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketCloudWebhookParticipantBuilder {

    private String type;
    private BitbucketCloudWebhookAccount user;
    private BitbucketCloudWebhookParticipantRole role;
    private Boolean approved;
    private BitbucketCloudWebhookParticipantState state;
    private Instant participatedOn;
    private Map<String, Object> additionalProperties;

    private BitbucketCloudWebhookParticipantBuilder() {}

    public static BitbucketCloudWebhookParticipantBuilder builder() {
        return new BitbucketCloudWebhookParticipantBuilder();
    }

    public static BitbucketCloudWebhookParticipantBuilder builder(final BitbucketCloudWebhookParticipant from) {
        return new BitbucketCloudWebhookParticipantBuilder()
                .type(from.type())
                .user(from.user())
                .role(from.role())
                .approved(from.approved())
                .state(from.state())
                .participatedOn(from.participatedOn())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCloudWebhookParticipantBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookParticipantBuilder user(final BitbucketCloudWebhookAccount user) {
        this.user = user;
        return this;
    }

    public BitbucketCloudWebhookParticipantBuilder role(final BitbucketCloudWebhookParticipantRole role) {
        this.role = role;
        return this;
    }

    public BitbucketCloudWebhookParticipantBuilder approved(final Boolean approved) {
        this.approved = approved;
        return this;
    }

    public BitbucketCloudWebhookParticipantBuilder state(final BitbucketCloudWebhookParticipantState state) {
        this.state = state;
        return this;
    }

    public BitbucketCloudWebhookParticipantBuilder participatedOn(final Instant participatedOn) {
        this.participatedOn = participatedOn;
        return this;
    }

    public BitbucketCloudWebhookParticipantBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCloudWebhookParticipant build() {
        return new BitbucketCloudWebhookParticipant(type, user, role, approved, state, participatedOn, additionalProperties);
    }
}
