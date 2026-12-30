package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketCloudWebhookTeamLinksBuilder {

    private BitbucketCloudWebhookLink avatar;
    private BitbucketCloudWebhookLink self;
    private BitbucketCloudWebhookLink html;
    private BitbucketCloudWebhookLink members;
    private BitbucketCloudWebhookLink projects;
    private BitbucketCloudWebhookLink repositories;
    private Map<String, Object> additionalProperties;

    private BitbucketCloudWebhookTeamLinksBuilder() {}

    public static BitbucketCloudWebhookTeamLinksBuilder builder() {
        return new BitbucketCloudWebhookTeamLinksBuilder();
    }

    public static BitbucketCloudWebhookTeamLinksBuilder builder(final BitbucketCloudWebhookTeamLinks from) {
        return new BitbucketCloudWebhookTeamLinksBuilder()
                .avatar(from.avatar())
                .self(from.self())
                .html(from.html())
                .members(from.members())
                .projects(from.projects())
                .repositories(from.repositories())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCloudWebhookTeamLinksBuilder avatar(final BitbucketCloudWebhookLink avatar) {
        this.avatar = avatar;
        return this;
    }

    public BitbucketCloudWebhookTeamLinksBuilder self(final BitbucketCloudWebhookLink self) {
        this.self = self;
        return this;
    }

    public BitbucketCloudWebhookTeamLinksBuilder html(final BitbucketCloudWebhookLink html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookTeamLinksBuilder members(final BitbucketCloudWebhookLink members) {
        this.members = members;
        return this;
    }

    public BitbucketCloudWebhookTeamLinksBuilder projects(final BitbucketCloudWebhookLink projects) {
        this.projects = projects;
        return this;
    }

    public BitbucketCloudWebhookTeamLinksBuilder repositories(final BitbucketCloudWebhookLink repositories) {
        this.repositories = repositories;
        return this;
    }

    public BitbucketCloudWebhookTeamLinksBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCloudWebhookTeamLinks build() {
        return new BitbucketCloudWebhookTeamLinks(avatar, self, html, members, projects, repositories, additionalProperties);
    }
}
