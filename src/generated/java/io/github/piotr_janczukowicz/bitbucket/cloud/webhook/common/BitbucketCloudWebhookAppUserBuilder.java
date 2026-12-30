package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketCloudWebhookAppUserBuilder {

    private String type;
    private BitbucketCloudWebhookAccountLinks links;
    private Instant createdOn;
    private String displayName;
    private String uuid;
    private String accountId;
    private String accountStatus;
    private String kind;
    private Map<String, Object> additionalProperties;

    private BitbucketCloudWebhookAppUserBuilder() {}

    public static BitbucketCloudWebhookAppUserBuilder builder() {
        return new BitbucketCloudWebhookAppUserBuilder();
    }

    public static BitbucketCloudWebhookAppUserBuilder builder(final BitbucketCloudWebhookAppUser from) {
        return new BitbucketCloudWebhookAppUserBuilder()
                .type(from.type())
                .links(from.links())
                .createdOn(from.createdOn())
                .displayName(from.displayName())
                .uuid(from.uuid())
                .accountId(from.accountId())
                .accountStatus(from.accountStatus())
                .kind(from.kind())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCloudWebhookAppUserBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookAppUserBuilder links(final BitbucketCloudWebhookAccountLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCloudWebhookAppUserBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketCloudWebhookAppUserBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public BitbucketCloudWebhookAppUserBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketCloudWebhookAppUserBuilder accountId(final String accountId) {
        this.accountId = accountId;
        return this;
    }

    public BitbucketCloudWebhookAppUserBuilder accountStatus(final String accountStatus) {
        this.accountStatus = accountStatus;
        return this;
    }

    public BitbucketCloudWebhookAppUserBuilder kind(final String kind) {
        this.kind = kind;
        return this;
    }

    public BitbucketCloudWebhookAppUserBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCloudWebhookAppUser build() {
        return new BitbucketCloudWebhookAppUser(type, links, createdOn, displayName, uuid, accountId, accountStatus, kind, additionalProperties);
    }
}
