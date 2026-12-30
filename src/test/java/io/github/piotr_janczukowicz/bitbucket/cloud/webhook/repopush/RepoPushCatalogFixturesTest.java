package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RepoPushCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushIsCopied() {
        final BitbucketCloudWebhookRepoPush fixture = RepoPushCatalogFixtures.webhookRepoPush();

        assertThat(BitbucketCloudWebhookRepoPushBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeIsCopied() {
        final BitbucketCloudWebhookRepoPushChange fixture = RepoPushCatalogFixtures.webhookRepoPushChange();

        assertThat(BitbucketCloudWebhookRepoPushChangeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeCommitIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeCommit fixture = RepoPushCatalogFixtures.webhookRepoPushChangeCommit();

        assertThat(BitbucketCloudWebhookRepoPushChangeCommitBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeCommitLinksIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeCommitLinks fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeCommitLinks();

        assertThat(BitbucketCloudWebhookRepoPushChangeCommitLinksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeCommitLinksApproveIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeCommitLinksApprove fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeCommitLinksApprove();

        assertThat(BitbucketCloudWebhookRepoPushChangeCommitLinksApproveBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeCommitLinksCommentsIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeCommitLinksComments fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeCommitLinksComments();

        assertThat(BitbucketCloudWebhookRepoPushChangeCommitLinksCommentsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeCommitLinksDiffIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeCommitLinksDiff fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeCommitLinksDiff();

        assertThat(BitbucketCloudWebhookRepoPushChangeCommitLinksDiffBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeCommitLinksHtmlIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeCommitLinksHtml fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeCommitLinksHtml();

        assertThat(BitbucketCloudWebhookRepoPushChangeCommitLinksHtmlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeCommitLinksPatchIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeCommitLinksPatch fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeCommitLinksPatch();

        assertThat(BitbucketCloudWebhookRepoPushChangeCommitLinksPatchBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeCommitLinksSelfIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeCommitLinksSelf fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeCommitLinksSelf();

        assertThat(BitbucketCloudWebhookRepoPushChangeCommitLinksSelfBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeCommitLinksStatusesIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeCommitLinksStatuses fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeCommitLinksStatuses();

        assertThat(BitbucketCloudWebhookRepoPushChangeCommitLinksStatusesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeCommitParentIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeCommitParent fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeCommitParent();

        assertThat(BitbucketCloudWebhookRepoPushChangeCommitParentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeCommitParentLinksIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeCommitParentLinks fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeCommitParentLinks();

        assertThat(BitbucketCloudWebhookRepoPushChangeCommitParentLinksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeCommitParentLinksHtmlIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeCommitParentLinksHtml fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeCommitParentLinksHtml();

        assertThat(BitbucketCloudWebhookRepoPushChangeCommitParentLinksHtmlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeCommitParentLinksSelfIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeCommitParentLinksSelf fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeCommitParentLinksSelf();

        assertThat(BitbucketCloudWebhookRepoPushChangeCommitParentLinksSelfBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeCommitSummaryIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeCommitSummary fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeCommitSummary();

        assertThat(BitbucketCloudWebhookRepoPushChangeCommitSummaryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeLinksIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeLinks fixture = RepoPushCatalogFixtures.webhookRepoPushChangeLinks();

        assertThat(BitbucketCloudWebhookRepoPushChangeLinksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeLinksCommitsIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeLinksCommits fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeLinksCommits();

        assertThat(BitbucketCloudWebhookRepoPushChangeLinksCommitsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeLinksDiffIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeLinksDiff fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeLinksDiff();

        assertThat(BitbucketCloudWebhookRepoPushChangeLinksDiffBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeLinksHtmlIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeLinksHtml fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeLinksHtml();

        assertThat(BitbucketCloudWebhookRepoPushChangeLinksHtmlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeNewIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeNew fixture = RepoPushCatalogFixtures.webhookRepoPushChangeNew();

        assertThat(BitbucketCloudWebhookRepoPushChangeNewBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeNewLinksIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeNewLinks fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeNewLinks();

        assertThat(BitbucketCloudWebhookRepoPushChangeNewLinksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeNewLinksCommitsIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeNewLinksCommits fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeNewLinksCommits();

        assertThat(BitbucketCloudWebhookRepoPushChangeNewLinksCommitsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeNewLinksHtmlIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeNewLinksHtml fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeNewLinksHtml();

        assertThat(BitbucketCloudWebhookRepoPushChangeNewLinksHtmlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeNewLinksPullrequestCreateIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeNewLinksPullrequestCreate fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeNewLinksPullrequestCreate();

        assertThat(BitbucketCloudWebhookRepoPushChangeNewLinksPullrequestCreateBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeNewLinksSelfIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeNewLinksSelf fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeNewLinksSelf();

        assertThat(BitbucketCloudWebhookRepoPushChangeNewLinksSelfBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeNewTargetIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeNewTarget fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeNewTarget();

        assertThat(BitbucketCloudWebhookRepoPushChangeNewTargetBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeNewTargetLinksIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeNewTargetLinks fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeNewTargetLinks();

        assertThat(BitbucketCloudWebhookRepoPushChangeNewTargetLinksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeNewTargetLinksHtmlIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeNewTargetLinksHtml fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeNewTargetLinksHtml();

        assertThat(BitbucketCloudWebhookRepoPushChangeNewTargetLinksHtmlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeNewTargetLinksSelfIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeNewTargetLinksSelf fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeNewTargetLinksSelf();

        assertThat(BitbucketCloudWebhookRepoPushChangeNewTargetLinksSelfBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeNewTargetParentIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeNewTargetParent fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeNewTargetParent();

        assertThat(BitbucketCloudWebhookRepoPushChangeNewTargetParentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeNewTargetParentLinksIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeNewTargetParentLinks fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeNewTargetParentLinks();

        assertThat(BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeNewTargetParentLinksHtmlIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksHtml fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeNewTargetParentLinksHtml();

        assertThat(BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksHtmlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeNewTargetParentLinksSelfIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksSelf fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeNewTargetParentLinksSelf();

        assertThat(BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksSelfBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeNewTargetSummaryIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeNewTargetSummary fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeNewTargetSummary();

        assertThat(BitbucketCloudWebhookRepoPushChangeNewTargetSummaryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeOldIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeOld fixture = RepoPushCatalogFixtures.webhookRepoPushChangeOld();

        assertThat(BitbucketCloudWebhookRepoPushChangeOldBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeOldLinksIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeOldLinks fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeOldLinks();

        assertThat(BitbucketCloudWebhookRepoPushChangeOldLinksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeOldLinksCommitsIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeOldLinksCommits fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeOldLinksCommits();

        assertThat(BitbucketCloudWebhookRepoPushChangeOldLinksCommitsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeOldLinksHtmlIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeOldLinksHtml fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeOldLinksHtml();

        assertThat(BitbucketCloudWebhookRepoPushChangeOldLinksHtmlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeOldLinksPullrequestCreateIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeOldLinksPullrequestCreate fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeOldLinksPullrequestCreate();

        assertThat(BitbucketCloudWebhookRepoPushChangeOldLinksPullrequestCreateBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeOldLinksSelfIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeOldLinksSelf fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeOldLinksSelf();

        assertThat(BitbucketCloudWebhookRepoPushChangeOldLinksSelfBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeOldTargetIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeOldTarget fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeOldTarget();

        assertThat(BitbucketCloudWebhookRepoPushChangeOldTargetBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeOldTargetLinksIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeOldTargetLinks fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeOldTargetLinks();

        assertThat(BitbucketCloudWebhookRepoPushChangeOldTargetLinksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeOldTargetLinksHtmlIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeOldTargetLinksHtml fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeOldTargetLinksHtml();

        assertThat(BitbucketCloudWebhookRepoPushChangeOldTargetLinksHtmlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeOldTargetLinksSelfIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeOldTargetLinksSelf fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeOldTargetLinksSelf();

        assertThat(BitbucketCloudWebhookRepoPushChangeOldTargetLinksSelfBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeOldTargetParentIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeOldTargetParent fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeOldTargetParent();

        assertThat(BitbucketCloudWebhookRepoPushChangeOldTargetParentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeOldTargetParentLinksIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeOldTargetParentLinks fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeOldTargetParentLinks();

        assertThat(BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeOldTargetParentLinksHtmlIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksHtml fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeOldTargetParentLinksHtml();

        assertThat(BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksHtmlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeOldTargetParentLinksSelfIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksSelf fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeOldTargetParentLinksSelf();

        assertThat(BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksSelfBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushChangeOldTargetSummaryIsCopied() {
        final BitbucketCloudWebhookRepoPushChangeOldTargetSummary fixture =
                RepoPushCatalogFixtures.webhookRepoPushChangeOldTargetSummary();

        assertThat(BitbucketCloudWebhookRepoPushChangeOldTargetSummaryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepoPushEventIsCopied() {
        final BitbucketCloudWebhookRepoPushEvent fixture = RepoPushCatalogFixtures.webhookRepoPushEvent();

        assertThat(BitbucketCloudWebhookRepoPushEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
