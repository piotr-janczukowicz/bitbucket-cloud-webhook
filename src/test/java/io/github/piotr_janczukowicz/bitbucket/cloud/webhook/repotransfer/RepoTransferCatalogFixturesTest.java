package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repotransfer;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RepoTransferCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoTransferEventIsCopied() {
        final BitbucketCloudWebhookRepoTransferEvent fixture = RepoTransferCatalogFixtures.webhookRepoTransferEvent();

        assertThat(BitbucketCloudWebhookRepoTransferEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkspaceIsCopied() {
        final BitbucketCloudWebhookWorkspace fixture = RepoTransferCatalogFixtures.webhookWorkspace();

        assertThat(BitbucketCloudWebhookWorkspaceBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkspaceLinksIsCopied() {
        final BitbucketCloudWebhookWorkspaceLinks fixture = RepoTransferCatalogFixtures.webhookWorkspaceLinks();

        assertThat(BitbucketCloudWebhookWorkspaceLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkspaceLinksAvatarIsCopied() {
        final BitbucketCloudWebhookWorkspaceLinksAvatar fixture =
                RepoTransferCatalogFixtures.webhookWorkspaceLinksAvatar();

        assertThat(BitbucketCloudWebhookWorkspaceLinksAvatarBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkspaceLinksHtmlIsCopied() {
        final BitbucketCloudWebhookWorkspaceLinksHtml fixture = RepoTransferCatalogFixtures.webhookWorkspaceLinksHtml();

        assertThat(BitbucketCloudWebhookWorkspaceLinksHtmlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkspaceLinksMembersIsCopied() {
        final BitbucketCloudWebhookWorkspaceLinksMembers fixture =
                RepoTransferCatalogFixtures.webhookWorkspaceLinksMembers();

        assertThat(BitbucketCloudWebhookWorkspaceLinksMembersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkspaceLinksOwnersIsCopied() {
        final BitbucketCloudWebhookWorkspaceLinksOwners fixture =
                RepoTransferCatalogFixtures.webhookWorkspaceLinksOwners();

        assertThat(BitbucketCloudWebhookWorkspaceLinksOwnersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkspaceLinksProjectsIsCopied() {
        final BitbucketCloudWebhookWorkspaceLinksProjects fixture =
                RepoTransferCatalogFixtures.webhookWorkspaceLinksProjects();

        assertThat(BitbucketCloudWebhookWorkspaceLinksProjectsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkspaceLinksRepositoriesIsCopied() {
        final BitbucketCloudWebhookWorkspaceLinksRepositories fixture =
                RepoTransferCatalogFixtures.webhookWorkspaceLinksRepositories();

        assertThat(BitbucketCloudWebhookWorkspaceLinksRepositoriesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkspaceLinksSelfIsCopied() {
        final BitbucketCloudWebhookWorkspaceLinksSelf fixture = RepoTransferCatalogFixtures.webhookWorkspaceLinksSelf();

        assertThat(BitbucketCloudWebhookWorkspaceLinksSelfBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookWorkspaceLinksSnippetsIsCopied() {
        final BitbucketCloudWebhookWorkspaceLinksSnippets fixture =
                RepoTransferCatalogFixtures.webhookWorkspaceLinksSnippets();

        assertThat(BitbucketCloudWebhookWorkspaceLinksSnippetsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
