package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repoupdated;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoUpdatedChangesBuilder {

    private BitbucketCloudWebhookRepoUpdatedChangesName name;
    private BitbucketCloudWebhookRepoUpdatedChangesWebsite website;
    private BitbucketCloudWebhookRepoUpdatedChangesLanguage language;
    private BitbucketCloudWebhookRepoUpdatedChangesLinks links;
    private BitbucketCloudWebhookRepoUpdatedChangesDescription description;
    private BitbucketCloudWebhookRepoUpdatedChangesFullName fullName;

    private BitbucketCloudWebhookRepoUpdatedChangesBuilder() {}

    public static BitbucketCloudWebhookRepoUpdatedChangesBuilder builder() {
        return new BitbucketCloudWebhookRepoUpdatedChangesBuilder();
    }

    public static BitbucketCloudWebhookRepoUpdatedChangesBuilder builder(final BitbucketCloudWebhookRepoUpdatedChanges from) {
        return new BitbucketCloudWebhookRepoUpdatedChangesBuilder()
                .name(from.name())
                .website(from.website())
                .language(from.language())
                .links(from.links())
                .description(from.description())
                .fullName(from.fullName());
    }

    public BitbucketCloudWebhookRepoUpdatedChangesBuilder name(final BitbucketCloudWebhookRepoUpdatedChangesName name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookRepoUpdatedChangesBuilder website(final BitbucketCloudWebhookRepoUpdatedChangesWebsite website) {
        this.website = website;
        return this;
    }

    public BitbucketCloudWebhookRepoUpdatedChangesBuilder language(final BitbucketCloudWebhookRepoUpdatedChangesLanguage language) {
        this.language = language;
        return this;
    }

    public BitbucketCloudWebhookRepoUpdatedChangesBuilder links(final BitbucketCloudWebhookRepoUpdatedChangesLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCloudWebhookRepoUpdatedChangesBuilder description(final BitbucketCloudWebhookRepoUpdatedChangesDescription description) {
        this.description = description;
        return this;
    }

    public BitbucketCloudWebhookRepoUpdatedChangesBuilder fullName(final BitbucketCloudWebhookRepoUpdatedChangesFullName fullName) {
        this.fullName = fullName;
        return this;
    }

    public BitbucketCloudWebhookRepoUpdatedChanges build() {
        return new BitbucketCloudWebhookRepoUpdatedChanges(name, website, language, links, description, fullName);
    }
}
