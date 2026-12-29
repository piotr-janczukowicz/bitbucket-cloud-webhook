package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketCloudWebhookUserBuilder {

    private String type;
    private BitbucketCloudWebhookUserLinks links;
    private Instant createdOn;
    private String displayName;
    private String uuid;
    private String accountId;
    private String accountStatus;
    private Boolean has2faEnabled;
    private String nickname;
    private Boolean isStaff;
    private Map<String, Object> additionalProperties;

    private BitbucketCloudWebhookUserBuilder() {}

    public static BitbucketCloudWebhookUserBuilder builder() {
        return new BitbucketCloudWebhookUserBuilder();
    }

    public static BitbucketCloudWebhookUserBuilder builder(final BitbucketCloudWebhookUser from) {
        return new BitbucketCloudWebhookUserBuilder()
                .type(from.type())
                .links(from.links())
                .createdOn(from.createdOn())
                .displayName(from.displayName())
                .uuid(from.uuid())
                .accountId(from.accountId())
                .accountStatus(from.accountStatus())
                .has2faEnabled(from.has2faEnabled())
                .nickname(from.nickname())
                .isStaff(from.isStaff())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCloudWebhookUserBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookUserBuilder links(final BitbucketCloudWebhookUserLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCloudWebhookUserBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketCloudWebhookUserBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public BitbucketCloudWebhookUserBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketCloudWebhookUserBuilder accountId(final String accountId) {
        this.accountId = accountId;
        return this;
    }

    public BitbucketCloudWebhookUserBuilder accountStatus(final String accountStatus) {
        this.accountStatus = accountStatus;
        return this;
    }

    public BitbucketCloudWebhookUserBuilder has2faEnabled(final Boolean has2faEnabled) {
        this.has2faEnabled = has2faEnabled;
        return this;
    }

    public BitbucketCloudWebhookUserBuilder nickname(final String nickname) {
        this.nickname = nickname;
        return this;
    }

    public BitbucketCloudWebhookUserBuilder isStaff(final Boolean isStaff) {
        this.isStaff = isStaff;
        return this;
    }

    public BitbucketCloudWebhookUserBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCloudWebhookUser build() {
        return new BitbucketCloudWebhookUser(type, links, createdOn, displayName, uuid, accountId, accountStatus, has2faEnabled, nickname, isStaff, additionalProperties);
    }
}
