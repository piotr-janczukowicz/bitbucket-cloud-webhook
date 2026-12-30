package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.projectupdated;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.CommonCatalogFixtures;

final class ProjectUpdatedCatalogFixtures {

    private ProjectUpdatedCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static BitbucketCloudWebhookProjectUpdatedChanges webhookProjectUpdatedChanges() {
        return BitbucketCloudWebhookProjectUpdatedChangesBuilder.builder()
                .description(webhookProjectUpdatedChangesDescription())
                .build();
    }

    static BitbucketCloudWebhookProjectUpdatedChangesDescription webhookProjectUpdatedChangesDescription() {
        return BitbucketCloudWebhookProjectUpdatedChangesDescriptionBuilder.builder()
                .old("old")
                .newValue("new")
                .build();
    }

    static BitbucketCloudWebhookProjectUpdatedEvent webhookProjectUpdatedEvent() {
        return BitbucketCloudWebhookProjectUpdatedEventBuilder.builder()
                .actor(CommonCatalogFixtures.webhookAppUser())
                .project(CommonCatalogFixtures.webhookProject())
                .changes(webhookProjectUpdatedChanges())
                .build();
    }
}
