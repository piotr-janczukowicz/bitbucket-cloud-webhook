package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repoupdated;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RepoUpdatedCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoUpdatedChangesIsCopied() {
        final BitbucketCloudWebhookRepoUpdatedChanges fixture = RepoUpdatedCatalogFixtures.webhookRepoUpdatedChanges();

        assertThat(BitbucketCloudWebhookRepoUpdatedChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoUpdatedChangesDescriptionIsCopied() {
        final BitbucketCloudWebhookRepoUpdatedChangesDescription fixture =
                RepoUpdatedCatalogFixtures.webhookRepoUpdatedChangesDescription();

        assertThat(BitbucketCloudWebhookRepoUpdatedChangesDescriptionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoUpdatedChangesFullNameIsCopied() {
        final BitbucketCloudWebhookRepoUpdatedChangesFullName fixture =
                RepoUpdatedCatalogFixtures.webhookRepoUpdatedChangesFullName();

        assertThat(BitbucketCloudWebhookRepoUpdatedChangesFullNameBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoUpdatedChangesLanguageIsCopied() {
        final BitbucketCloudWebhookRepoUpdatedChangesLanguage fixture =
                RepoUpdatedCatalogFixtures.webhookRepoUpdatedChangesLanguage();

        assertThat(BitbucketCloudWebhookRepoUpdatedChangesLanguageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoUpdatedChangesLinksIsCopied() {
        final BitbucketCloudWebhookRepoUpdatedChangesLinks fixture =
                RepoUpdatedCatalogFixtures.webhookRepoUpdatedChangesLinks();

        assertThat(BitbucketCloudWebhookRepoUpdatedChangesLinksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoUpdatedChangesLinksNewIsCopied() {
        final BitbucketCloudWebhookRepoUpdatedChangesLinksNew fixture =
                RepoUpdatedCatalogFixtures.webhookRepoUpdatedChangesLinksNew();

        assertThat(BitbucketCloudWebhookRepoUpdatedChangesLinksNewBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoUpdatedChangesLinksNewAvatarIsCopied() {
        final BitbucketCloudWebhookRepoUpdatedChangesLinksNewAvatar fixture =
                RepoUpdatedCatalogFixtures.webhookRepoUpdatedChangesLinksNewAvatar();

        assertThat(BitbucketCloudWebhookRepoUpdatedChangesLinksNewAvatarBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoUpdatedChangesLinksNewHtmlIsCopied() {
        final BitbucketCloudWebhookRepoUpdatedChangesLinksNewHtml fixture =
                RepoUpdatedCatalogFixtures.webhookRepoUpdatedChangesLinksNewHtml();

        assertThat(BitbucketCloudWebhookRepoUpdatedChangesLinksNewHtmlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoUpdatedChangesLinksNewSelfIsCopied() {
        final BitbucketCloudWebhookRepoUpdatedChangesLinksNewSelf fixture =
                RepoUpdatedCatalogFixtures.webhookRepoUpdatedChangesLinksNewSelf();

        assertThat(BitbucketCloudWebhookRepoUpdatedChangesLinksNewSelfBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoUpdatedChangesLinksOldIsCopied() {
        final BitbucketCloudWebhookRepoUpdatedChangesLinksOld fixture =
                RepoUpdatedCatalogFixtures.webhookRepoUpdatedChangesLinksOld();

        assertThat(BitbucketCloudWebhookRepoUpdatedChangesLinksOldBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoUpdatedChangesLinksOldAvatarIsCopied() {
        final BitbucketCloudWebhookRepoUpdatedChangesLinksOldAvatar fixture =
                RepoUpdatedCatalogFixtures.webhookRepoUpdatedChangesLinksOldAvatar();

        assertThat(BitbucketCloudWebhookRepoUpdatedChangesLinksOldAvatarBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoUpdatedChangesLinksOldHtmlIsCopied() {
        final BitbucketCloudWebhookRepoUpdatedChangesLinksOldHtml fixture =
                RepoUpdatedCatalogFixtures.webhookRepoUpdatedChangesLinksOldHtml();

        assertThat(BitbucketCloudWebhookRepoUpdatedChangesLinksOldHtmlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoUpdatedChangesLinksOldSelfIsCopied() {
        final BitbucketCloudWebhookRepoUpdatedChangesLinksOldSelf fixture =
                RepoUpdatedCatalogFixtures.webhookRepoUpdatedChangesLinksOldSelf();

        assertThat(BitbucketCloudWebhookRepoUpdatedChangesLinksOldSelfBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoUpdatedChangesNameIsCopied() {
        final BitbucketCloudWebhookRepoUpdatedChangesName fixture =
                RepoUpdatedCatalogFixtures.webhookRepoUpdatedChangesName();

        assertThat(BitbucketCloudWebhookRepoUpdatedChangesNameBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoUpdatedChangesWebsiteIsCopied() {
        final BitbucketCloudWebhookRepoUpdatedChangesWebsite fixture =
                RepoUpdatedCatalogFixtures.webhookRepoUpdatedChangesWebsite();

        assertThat(BitbucketCloudWebhookRepoUpdatedChangesWebsiteBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoUpdatedEventIsCopied() {
        final BitbucketCloudWebhookRepoUpdatedEvent fixture = RepoUpdatedCatalogFixtures.webhookRepoUpdatedEvent();

        assertThat(BitbucketCloudWebhookRepoUpdatedEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
