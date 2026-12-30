package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repoupdated;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.CommonCatalogFixtures;

final class RepoUpdatedCatalogFixtures {

    private RepoUpdatedCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static BitbucketCloudWebhookRepoUpdatedChanges webhookRepoUpdatedChanges() {
        return BitbucketCloudWebhookRepoUpdatedChangesBuilder.builder()
                .name(webhookRepoUpdatedChangesName())
                .website(webhookRepoUpdatedChangesWebsite())
                .language(webhookRepoUpdatedChangesLanguage())
                .links(webhookRepoUpdatedChangesLinks())
                .description(webhookRepoUpdatedChangesDescription())
                .fullName(webhookRepoUpdatedChangesFullName())
                .build();
    }

    static BitbucketCloudWebhookRepoUpdatedChangesDescription webhookRepoUpdatedChangesDescription() {
        return BitbucketCloudWebhookRepoUpdatedChangesDescriptionBuilder.builder()
                .newValue("new")
                .old("old")
                .build();
    }

    static BitbucketCloudWebhookRepoUpdatedChangesFullName webhookRepoUpdatedChangesFullName() {
        return BitbucketCloudWebhookRepoUpdatedChangesFullNameBuilder.builder()
                .newValue("new")
                .old("old")
                .build();
    }

    static BitbucketCloudWebhookRepoUpdatedChangesLanguage webhookRepoUpdatedChangesLanguage() {
        return BitbucketCloudWebhookRepoUpdatedChangesLanguageBuilder.builder()
                .newValue("new")
                .old("old")
                .build();
    }

    static BitbucketCloudWebhookRepoUpdatedChangesLinks webhookRepoUpdatedChangesLinks() {
        return BitbucketCloudWebhookRepoUpdatedChangesLinksBuilder.builder()
                .newValue(webhookRepoUpdatedChangesLinksNew())
                .old(webhookRepoUpdatedChangesLinksOld())
                .build();
    }

    static BitbucketCloudWebhookRepoUpdatedChangesLinksNew webhookRepoUpdatedChangesLinksNew() {
        return BitbucketCloudWebhookRepoUpdatedChangesLinksNewBuilder.builder()
                .avatar(webhookRepoUpdatedChangesLinksNewAvatar())
                .self(webhookRepoUpdatedChangesLinksNewSelf())
                .html(webhookRepoUpdatedChangesLinksNewHtml())
                .build();
    }

    static BitbucketCloudWebhookRepoUpdatedChangesLinksNewAvatar webhookRepoUpdatedChangesLinksNewAvatar() {
        return BitbucketCloudWebhookRepoUpdatedChangesLinksNewAvatarBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoUpdatedChangesLinksNewHtml webhookRepoUpdatedChangesLinksNewHtml() {
        return BitbucketCloudWebhookRepoUpdatedChangesLinksNewHtmlBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoUpdatedChangesLinksNewSelf webhookRepoUpdatedChangesLinksNewSelf() {
        return BitbucketCloudWebhookRepoUpdatedChangesLinksNewSelfBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoUpdatedChangesLinksOld webhookRepoUpdatedChangesLinksOld() {
        return BitbucketCloudWebhookRepoUpdatedChangesLinksOldBuilder.builder()
                .avatar(webhookRepoUpdatedChangesLinksOldAvatar())
                .self(webhookRepoUpdatedChangesLinksOldSelf())
                .html(webhookRepoUpdatedChangesLinksOldHtml())
                .build();
    }

    static BitbucketCloudWebhookRepoUpdatedChangesLinksOldAvatar webhookRepoUpdatedChangesLinksOldAvatar() {
        return BitbucketCloudWebhookRepoUpdatedChangesLinksOldAvatarBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoUpdatedChangesLinksOldHtml webhookRepoUpdatedChangesLinksOldHtml() {
        return BitbucketCloudWebhookRepoUpdatedChangesLinksOldHtmlBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoUpdatedChangesLinksOldSelf webhookRepoUpdatedChangesLinksOldSelf() {
        return BitbucketCloudWebhookRepoUpdatedChangesLinksOldSelfBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoUpdatedChangesName webhookRepoUpdatedChangesName() {
        return BitbucketCloudWebhookRepoUpdatedChangesNameBuilder.builder()
                .newValue("new")
                .old("old")
                .build();
    }

    static BitbucketCloudWebhookRepoUpdatedChangesWebsite webhookRepoUpdatedChangesWebsite() {
        return BitbucketCloudWebhookRepoUpdatedChangesWebsiteBuilder.builder()
                .newValue("new")
                .old("old")
                .build();
    }

    static BitbucketCloudWebhookRepoUpdatedEvent webhookRepoUpdatedEvent() {
        return BitbucketCloudWebhookRepoUpdatedEventBuilder.builder()
                .actor(CommonCatalogFixtures.webhookAppUser())
                .repository(CommonCatalogFixtures.webhookRepository())
                .changes(webhookRepoUpdatedChanges())
                .build();
    }
}
