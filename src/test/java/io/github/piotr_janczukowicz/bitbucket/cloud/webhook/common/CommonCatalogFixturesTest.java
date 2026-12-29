package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CommonCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookAccountLinksIsCopied() {
        final BitbucketCloudWebhookAccountLinks fixture = CommonCatalogFixtures.webhookAccountLinks();

        assertThat(BitbucketCloudWebhookAccountLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookAppUserIsCopied() {
        final BitbucketCloudWebhookAppUser fixture = CommonCatalogFixtures.webhookAppUser();

        assertThat(BitbucketCloudWebhookAppUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookAuthorIsCopied() {
        final BitbucketCloudWebhookAuthor fixture = CommonCatalogFixtures.webhookAuthor();

        assertThat(BitbucketCloudWebhookAuthorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookBranchIsCopied() {
        final BitbucketCloudWebhookBranch fixture = CommonCatalogFixtures.webhookBranch();

        assertThat(BitbucketCloudWebhookBranchBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookBranchLinksIsCopied() {
        final BitbucketCloudWebhookBranchLinks fixture = CommonCatalogFixtures.webhookBranchLinks();

        assertThat(BitbucketCloudWebhookBranchLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookBranchLinksCommitsIsCopied() {
        final BitbucketCloudWebhookBranchLinksCommits fixture = CommonCatalogFixtures.webhookBranchLinksCommits();

        assertThat(BitbucketCloudWebhookBranchLinksCommitsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookBranchLinksHtmlIsCopied() {
        final BitbucketCloudWebhookBranchLinksHtml fixture = CommonCatalogFixtures.webhookBranchLinksHtml();

        assertThat(BitbucketCloudWebhookBranchLinksHtmlBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookBranchLinksSelfIsCopied() {
        final BitbucketCloudWebhookBranchLinksSelf fixture = CommonCatalogFixtures.webhookBranchLinksSelf();

        assertThat(BitbucketCloudWebhookBranchLinksSelfBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCommentResolutionIsCopied() {
        final BitbucketCloudWebhookCommentResolution fixture = CommonCatalogFixtures.webhookCommentResolution();

        assertThat(BitbucketCloudWebhookCommentResolutionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCommitIsCopied() {
        final BitbucketCloudWebhookCommit fixture = CommonCatalogFixtures.webhookCommit();

        assertThat(BitbucketCloudWebhookCommitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCommitCommentIsCopied() {
        final BitbucketCloudWebhookCommitComment fixture = CommonCatalogFixtures.webhookCommitComment();

        assertThat(BitbucketCloudWebhookCommitCommentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCommitCommentContentIsCopied() {
        final BitbucketCloudWebhookCommitCommentContent fixture = CommonCatalogFixtures.webhookCommitCommentContent();

        assertThat(BitbucketCloudWebhookCommitCommentContentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCommitCommentInlineIsCopied() {
        final BitbucketCloudWebhookCommitCommentInline fixture = CommonCatalogFixtures.webhookCommitCommentInline();

        assertThat(BitbucketCloudWebhookCommitCommentInlineBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCommitCommentLinksIsCopied() {
        final BitbucketCloudWebhookCommitCommentLinks fixture = CommonCatalogFixtures.webhookCommitCommentLinks();

        assertThat(BitbucketCloudWebhookCommitCommentLinksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCommitCommentLinksCodeIsCopied() {
        final BitbucketCloudWebhookCommitCommentLinksCode fixture =
                CommonCatalogFixtures.webhookCommitCommentLinksCode();

        assertThat(BitbucketCloudWebhookCommitCommentLinksCodeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCommitCommentLinksHtmlIsCopied() {
        final BitbucketCloudWebhookCommitCommentLinksHtml fixture =
                CommonCatalogFixtures.webhookCommitCommentLinksHtml();

        assertThat(BitbucketCloudWebhookCommitCommentLinksHtmlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCommitCommentLinksSelfIsCopied() {
        final BitbucketCloudWebhookCommitCommentLinksSelf fixture =
                CommonCatalogFixtures.webhookCommitCommentLinksSelf();

        assertThat(BitbucketCloudWebhookCommitCommentLinksSelfBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCommitSummaryIsCopied() {
        final BitbucketCloudWebhookCommitSummary fixture = CommonCatalogFixtures.webhookCommitSummary();

        assertThat(BitbucketCloudWebhookCommitSummaryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCommitstatusIsCopied() {
        final BitbucketCloudWebhookCommitstatus fixture = CommonCatalogFixtures.webhookCommitstatus();

        assertThat(BitbucketCloudWebhookCommitstatusBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCommitstatusLinksIsCopied() {
        final BitbucketCloudWebhookCommitstatusLinks fixture = CommonCatalogFixtures.webhookCommitstatusLinks();

        assertThat(BitbucketCloudWebhookCommitstatusLinksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCommitstatusLinksCommitIsCopied() {
        final BitbucketCloudWebhookCommitstatusLinksCommit fixture =
                CommonCatalogFixtures.webhookCommitstatusLinksCommit();

        assertThat(BitbucketCloudWebhookCommitstatusLinksCommitBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCommitstatusLinksSelfIsCopied() {
        final BitbucketCloudWebhookCommitstatusLinksSelf fixture = CommonCatalogFixtures.webhookCommitstatusLinksSelf();

        assertThat(BitbucketCloudWebhookCommitstatusLinksSelfBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookCommitterIsCopied() {
        final BitbucketCloudWebhookCommitter fixture = CommonCatalogFixtures.webhookCommitter();

        assertThat(BitbucketCloudWebhookCommitterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueIsCopied() {
        final BitbucketCloudWebhookIssue fixture = CommonCatalogFixtures.webhookIssue();

        assertThat(BitbucketCloudWebhookIssueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueCommentIsCopied() {
        final BitbucketCloudWebhookIssueComment fixture = CommonCatalogFixtures.webhookIssueComment();

        assertThat(BitbucketCloudWebhookIssueCommentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueCommentContentIsCopied() {
        final BitbucketCloudWebhookIssueCommentContent fixture = CommonCatalogFixtures.webhookIssueCommentContent();

        assertThat(BitbucketCloudWebhookIssueCommentContentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueCommentInlineIsCopied() {
        final BitbucketCloudWebhookIssueCommentInline fixture = CommonCatalogFixtures.webhookIssueCommentInline();

        assertThat(BitbucketCloudWebhookIssueCommentInlineBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueCommentLinksIsCopied() {
        final BitbucketCloudWebhookIssueCommentLinks fixture = CommonCatalogFixtures.webhookIssueCommentLinks();

        assertThat(BitbucketCloudWebhookIssueCommentLinksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueCommentLinksCodeIsCopied() {
        final BitbucketCloudWebhookIssueCommentLinksCode fixture = CommonCatalogFixtures.webhookIssueCommentLinksCode();

        assertThat(BitbucketCloudWebhookIssueCommentLinksCodeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueCommentLinksHtmlIsCopied() {
        final BitbucketCloudWebhookIssueCommentLinksHtml fixture = CommonCatalogFixtures.webhookIssueCommentLinksHtml();

        assertThat(BitbucketCloudWebhookIssueCommentLinksHtmlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueCommentLinksSelfIsCopied() {
        final BitbucketCloudWebhookIssueCommentLinksSelf fixture = CommonCatalogFixtures.webhookIssueCommentLinksSelf();

        assertThat(BitbucketCloudWebhookIssueCommentLinksSelfBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueContentIsCopied() {
        final BitbucketCloudWebhookIssueContent fixture = CommonCatalogFixtures.webhookIssueContent();

        assertThat(BitbucketCloudWebhookIssueContentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueLinksIsCopied() {
        final BitbucketCloudWebhookIssueLinks fixture = CommonCatalogFixtures.webhookIssueLinks();

        assertThat(BitbucketCloudWebhookIssueLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueLinksHtmlIsCopied() {
        final BitbucketCloudWebhookIssueLinksHtml fixture = CommonCatalogFixtures.webhookIssueLinksHtml();

        assertThat(BitbucketCloudWebhookIssueLinksHtmlBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueLinksSelfIsCopied() {
        final BitbucketCloudWebhookIssueLinksSelf fixture = CommonCatalogFixtures.webhookIssueLinksSelf();

        assertThat(BitbucketCloudWebhookIssueLinksSelfBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueMilestoneIsCopied() {
        final BitbucketCloudWebhookIssueMilestone fixture = CommonCatalogFixtures.webhookIssueMilestone();

        assertThat(BitbucketCloudWebhookIssueMilestoneBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookIssueVersionIsCopied() {
        final BitbucketCloudWebhookIssueVersion fixture = CommonCatalogFixtures.webhookIssueVersion();

        assertThat(BitbucketCloudWebhookIssueVersionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookLinkIsCopied() {
        final BitbucketCloudWebhookLink fixture = CommonCatalogFixtures.webhookLink();

        assertThat(BitbucketCloudWebhookLinkBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookParticipantIsCopied() {
        final BitbucketCloudWebhookParticipant fixture = CommonCatalogFixtures.webhookParticipant();

        assertThat(BitbucketCloudWebhookParticipantBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectIsCopied() {
        final BitbucketCloudWebhookProject fixture = CommonCatalogFixtures.webhookProject();

        assertThat(BitbucketCloudWebhookProjectBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectLinksIsCopied() {
        final BitbucketCloudWebhookProjectLinks fixture = CommonCatalogFixtures.webhookProjectLinks();

        assertThat(BitbucketCloudWebhookProjectLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectLinksAvatarIsCopied() {
        final BitbucketCloudWebhookProjectLinksAvatar fixture = CommonCatalogFixtures.webhookProjectLinksAvatar();

        assertThat(BitbucketCloudWebhookProjectLinksAvatarBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectLinksHtmlIsCopied() {
        final BitbucketCloudWebhookProjectLinksHtml fixture = CommonCatalogFixtures.webhookProjectLinksHtml();

        assertThat(BitbucketCloudWebhookProjectLinksHtmlBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookProjectLinksSelfIsCopied() {
        final BitbucketCloudWebhookProjectLinksSelf fixture = CommonCatalogFixtures.webhookProjectLinksSelf();

        assertThat(BitbucketCloudWebhookProjectLinksSelfBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestIsCopied() {
        final BitbucketCloudWebhookPullrequest fixture = CommonCatalogFixtures.webhookPullrequest();

        assertThat(BitbucketCloudWebhookPullrequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestCommentIsCopied() {
        final BitbucketCloudWebhookPullrequestComment fixture = CommonCatalogFixtures.webhookPullrequestComment();

        assertThat(BitbucketCloudWebhookPullrequestCommentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestCommentContentIsCopied() {
        final BitbucketCloudWebhookPullrequestCommentContent fixture =
                CommonCatalogFixtures.webhookPullrequestCommentContent();

        assertThat(BitbucketCloudWebhookPullrequestCommentContentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestCommentInlineIsCopied() {
        final BitbucketCloudWebhookPullrequestCommentInline fixture =
                CommonCatalogFixtures.webhookPullrequestCommentInline();

        assertThat(BitbucketCloudWebhookPullrequestCommentInlineBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestCommentLinksIsCopied() {
        final BitbucketCloudWebhookPullrequestCommentLinks fixture =
                CommonCatalogFixtures.webhookPullrequestCommentLinks();

        assertThat(BitbucketCloudWebhookPullrequestCommentLinksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestCommentLinksCodeIsCopied() {
        final BitbucketCloudWebhookPullrequestCommentLinksCode fixture =
                CommonCatalogFixtures.webhookPullrequestCommentLinksCode();

        assertThat(BitbucketCloudWebhookPullrequestCommentLinksCodeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestCommentLinksHtmlIsCopied() {
        final BitbucketCloudWebhookPullrequestCommentLinksHtml fixture =
                CommonCatalogFixtures.webhookPullrequestCommentLinksHtml();

        assertThat(BitbucketCloudWebhookPullrequestCommentLinksHtmlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestCommentLinksSelfIsCopied() {
        final BitbucketCloudWebhookPullrequestCommentLinksSelf fixture =
                CommonCatalogFixtures.webhookPullrequestCommentLinksSelf();

        assertThat(BitbucketCloudWebhookPullrequestCommentLinksSelfBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestEndpointIsCopied() {
        final BitbucketCloudWebhookPullrequestEndpoint fixture = CommonCatalogFixtures.webhookPullrequestEndpoint();

        assertThat(BitbucketCloudWebhookPullrequestEndpointBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestEndpointBranchIsCopied() {
        final BitbucketCloudWebhookPullrequestEndpointBranch fixture =
                CommonCatalogFixtures.webhookPullrequestEndpointBranch();

        assertThat(BitbucketCloudWebhookPullrequestEndpointBranchBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestEndpointCommitIsCopied() {
        final BitbucketCloudWebhookPullrequestEndpointCommit fixture =
                CommonCatalogFixtures.webhookPullrequestEndpointCommit();

        assertThat(BitbucketCloudWebhookPullrequestEndpointCommitBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestEndpointCommitLinksIsCopied() {
        final BitbucketCloudWebhookPullrequestEndpointCommitLinks fixture =
                CommonCatalogFixtures.webhookPullrequestEndpointCommitLinks();

        assertThat(BitbucketCloudWebhookPullrequestEndpointCommitLinksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestEndpointCommitLinksHtmlIsCopied() {
        final BitbucketCloudWebhookPullrequestEndpointCommitLinksHtml fixture =
                CommonCatalogFixtures.webhookPullrequestEndpointCommitLinksHtml();

        assertThat(BitbucketCloudWebhookPullrequestEndpointCommitLinksHtmlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestEndpointCommitLinksSelfIsCopied() {
        final BitbucketCloudWebhookPullrequestEndpointCommitLinksSelf fixture =
                CommonCatalogFixtures.webhookPullrequestEndpointCommitLinksSelf();

        assertThat(BitbucketCloudWebhookPullrequestEndpointCommitLinksSelfBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestLinksIsCopied() {
        final BitbucketCloudWebhookPullrequestLinks fixture = CommonCatalogFixtures.webhookPullrequestLinks();

        assertThat(BitbucketCloudWebhookPullrequestLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestLinksActivityIsCopied() {
        final BitbucketCloudWebhookPullrequestLinksActivity fixture =
                CommonCatalogFixtures.webhookPullrequestLinksActivity();

        assertThat(BitbucketCloudWebhookPullrequestLinksActivityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestLinksApproveIsCopied() {
        final BitbucketCloudWebhookPullrequestLinksApprove fixture =
                CommonCatalogFixtures.webhookPullrequestLinksApprove();

        assertThat(BitbucketCloudWebhookPullrequestLinksApproveBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestLinksCommentsIsCopied() {
        final BitbucketCloudWebhookPullrequestLinksComments fixture =
                CommonCatalogFixtures.webhookPullrequestLinksComments();

        assertThat(BitbucketCloudWebhookPullrequestLinksCommentsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestLinksCommitsIsCopied() {
        final BitbucketCloudWebhookPullrequestLinksCommits fixture =
                CommonCatalogFixtures.webhookPullrequestLinksCommits();

        assertThat(BitbucketCloudWebhookPullrequestLinksCommitsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestLinksDeclineIsCopied() {
        final BitbucketCloudWebhookPullrequestLinksDecline fixture =
                CommonCatalogFixtures.webhookPullrequestLinksDecline();

        assertThat(BitbucketCloudWebhookPullrequestLinksDeclineBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestLinksDiffIsCopied() {
        final BitbucketCloudWebhookPullrequestLinksDiff fixture = CommonCatalogFixtures.webhookPullrequestLinksDiff();

        assertThat(BitbucketCloudWebhookPullrequestLinksDiffBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestLinksDiffstatIsCopied() {
        final BitbucketCloudWebhookPullrequestLinksDiffstat fixture =
                CommonCatalogFixtures.webhookPullrequestLinksDiffstat();

        assertThat(BitbucketCloudWebhookPullrequestLinksDiffstatBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestLinksHtmlIsCopied() {
        final BitbucketCloudWebhookPullrequestLinksHtml fixture = CommonCatalogFixtures.webhookPullrequestLinksHtml();

        assertThat(BitbucketCloudWebhookPullrequestLinksHtmlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestLinksMergeIsCopied() {
        final BitbucketCloudWebhookPullrequestLinksMerge fixture = CommonCatalogFixtures.webhookPullrequestLinksMerge();

        assertThat(BitbucketCloudWebhookPullrequestLinksMergeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestLinksMergeabilityChecksIsCopied() {
        final BitbucketCloudWebhookPullrequestLinksMergeabilityChecks fixture =
                CommonCatalogFixtures.webhookPullrequestLinksMergeabilityChecks();

        assertThat(BitbucketCloudWebhookPullrequestLinksMergeabilityChecksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestLinksRequestChangesIsCopied() {
        final BitbucketCloudWebhookPullrequestLinksRequestChanges fixture =
                CommonCatalogFixtures.webhookPullrequestLinksRequestChanges();

        assertThat(BitbucketCloudWebhookPullrequestLinksRequestChangesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestLinksSelfIsCopied() {
        final BitbucketCloudWebhookPullrequestLinksSelf fixture = CommonCatalogFixtures.webhookPullrequestLinksSelf();

        assertThat(BitbucketCloudWebhookPullrequestLinksSelfBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestLinksStatusesIsCopied() {
        final BitbucketCloudWebhookPullrequestLinksStatuses fixture =
                CommonCatalogFixtures.webhookPullrequestLinksStatuses();

        assertThat(BitbucketCloudWebhookPullrequestLinksStatusesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestMergeCommitIsCopied() {
        final BitbucketCloudWebhookPullrequestMergeCommit fixture =
                CommonCatalogFixtures.webhookPullrequestMergeCommit();

        assertThat(BitbucketCloudWebhookPullrequestMergeCommitBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestMergeCommitLinksIsCopied() {
        final BitbucketCloudWebhookPullrequestMergeCommitLinks fixture =
                CommonCatalogFixtures.webhookPullrequestMergeCommitLinks();

        assertThat(BitbucketCloudWebhookPullrequestMergeCommitLinksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestMergeCommitLinksHtmlIsCopied() {
        final BitbucketCloudWebhookPullrequestMergeCommitLinksHtml fixture =
                CommonCatalogFixtures.webhookPullrequestMergeCommitLinksHtml();

        assertThat(BitbucketCloudWebhookPullrequestMergeCommitLinksHtmlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestMergeCommitLinksSelfIsCopied() {
        final BitbucketCloudWebhookPullrequestMergeCommitLinksSelf fixture =
                CommonCatalogFixtures.webhookPullrequestMergeCommitLinksSelf();

        assertThat(BitbucketCloudWebhookPullrequestMergeCommitLinksSelfBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestRenderedIsCopied() {
        final BitbucketCloudWebhookPullrequestRendered fixture = CommonCatalogFixtures.webhookPullrequestRendered();

        assertThat(BitbucketCloudWebhookPullrequestRenderedBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestRenderedDescriptionIsCopied() {
        final BitbucketCloudWebhookPullrequestRenderedDescription fixture =
                CommonCatalogFixtures.webhookPullrequestRenderedDescription();

        assertThat(BitbucketCloudWebhookPullrequestRenderedDescriptionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestRenderedReasonIsCopied() {
        final BitbucketCloudWebhookPullrequestRenderedReason fixture =
                CommonCatalogFixtures.webhookPullrequestRenderedReason();

        assertThat(BitbucketCloudWebhookPullrequestRenderedReasonBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestRenderedTitleIsCopied() {
        final BitbucketCloudWebhookPullrequestRenderedTitle fixture =
                CommonCatalogFixtures.webhookPullrequestRenderedTitle();

        assertThat(BitbucketCloudWebhookPullrequestRenderedTitleBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestSummaryIsCopied() {
        final BitbucketCloudWebhookPullrequestSummary fixture = CommonCatalogFixtures.webhookPullrequestSummary();

        assertThat(BitbucketCloudWebhookPullrequestSummaryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryIsCopied() {
        final BitbucketCloudWebhookRepository fixture = CommonCatalogFixtures.webhookRepository();

        assertThat(BitbucketCloudWebhookRepositoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryLinksIsCopied() {
        final BitbucketCloudWebhookRepositoryLinks fixture = CommonCatalogFixtures.webhookRepositoryLinks();

        assertThat(BitbucketCloudWebhookRepositoryLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryLinksAvatarIsCopied() {
        final BitbucketCloudWebhookRepositoryLinksAvatar fixture = CommonCatalogFixtures.webhookRepositoryLinksAvatar();

        assertThat(BitbucketCloudWebhookRepositoryLinksAvatarBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryLinksBranchesIsCopied() {
        final BitbucketCloudWebhookRepositoryLinksBranches fixture =
                CommonCatalogFixtures.webhookRepositoryLinksBranches();

        assertThat(BitbucketCloudWebhookRepositoryLinksBranchesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryLinksCloneIsCopied() {
        final BitbucketCloudWebhookRepositoryLinksClone fixture = CommonCatalogFixtures.webhookRepositoryLinksClone();

        assertThat(BitbucketCloudWebhookRepositoryLinksCloneBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryLinksCommitsIsCopied() {
        final BitbucketCloudWebhookRepositoryLinksCommits fixture =
                CommonCatalogFixtures.webhookRepositoryLinksCommits();

        assertThat(BitbucketCloudWebhookRepositoryLinksCommitsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryLinksDownloadsIsCopied() {
        final BitbucketCloudWebhookRepositoryLinksDownloads fixture =
                CommonCatalogFixtures.webhookRepositoryLinksDownloads();

        assertThat(BitbucketCloudWebhookRepositoryLinksDownloadsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryLinksForksIsCopied() {
        final BitbucketCloudWebhookRepositoryLinksForks fixture = CommonCatalogFixtures.webhookRepositoryLinksForks();

        assertThat(BitbucketCloudWebhookRepositoryLinksForksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryLinksHooksIsCopied() {
        final BitbucketCloudWebhookRepositoryLinksHooks fixture = CommonCatalogFixtures.webhookRepositoryLinksHooks();

        assertThat(BitbucketCloudWebhookRepositoryLinksHooksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryLinksHtmlIsCopied() {
        final BitbucketCloudWebhookRepositoryLinksHtml fixture = CommonCatalogFixtures.webhookRepositoryLinksHtml();

        assertThat(BitbucketCloudWebhookRepositoryLinksHtmlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryLinksPullrequestsIsCopied() {
        final BitbucketCloudWebhookRepositoryLinksPullrequests fixture =
                CommonCatalogFixtures.webhookRepositoryLinksPullrequests();

        assertThat(BitbucketCloudWebhookRepositoryLinksPullrequestsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryLinksSelfIsCopied() {
        final BitbucketCloudWebhookRepositoryLinksSelf fixture = CommonCatalogFixtures.webhookRepositoryLinksSelf();

        assertThat(BitbucketCloudWebhookRepositoryLinksSelfBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryLinksSourceIsCopied() {
        final BitbucketCloudWebhookRepositoryLinksSource fixture = CommonCatalogFixtures.webhookRepositoryLinksSource();

        assertThat(BitbucketCloudWebhookRepositoryLinksSourceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryLinksTagsIsCopied() {
        final BitbucketCloudWebhookRepositoryLinksTags fixture = CommonCatalogFixtures.webhookRepositoryLinksTags();

        assertThat(BitbucketCloudWebhookRepositoryLinksTagsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookRepositoryLinksWatchersIsCopied() {
        final BitbucketCloudWebhookRepositoryLinksWatchers fixture =
                CommonCatalogFixtures.webhookRepositoryLinksWatchers();

        assertThat(BitbucketCloudWebhookRepositoryLinksWatchersBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSnippetIsCopied() {
        final BitbucketCloudWebhookSnippet fixture = CommonCatalogFixtures.webhookSnippet();

        assertThat(BitbucketCloudWebhookSnippetBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSnippetCommitIsCopied() {
        final BitbucketCloudWebhookSnippetCommit fixture = CommonCatalogFixtures.webhookSnippetCommit();

        assertThat(BitbucketCloudWebhookSnippetCommitBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSnippetCommitLinksIsCopied() {
        final BitbucketCloudWebhookSnippetCommitLinks fixture = CommonCatalogFixtures.webhookSnippetCommitLinks();

        assertThat(BitbucketCloudWebhookSnippetCommitLinksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSnippetCommitLinksDiffIsCopied() {
        final BitbucketCloudWebhookSnippetCommitLinksDiff fixture =
                CommonCatalogFixtures.webhookSnippetCommitLinksDiff();

        assertThat(BitbucketCloudWebhookSnippetCommitLinksDiffBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSnippetCommitLinksHtmlIsCopied() {
        final BitbucketCloudWebhookSnippetCommitLinksHtml fixture =
                CommonCatalogFixtures.webhookSnippetCommitLinksHtml();

        assertThat(BitbucketCloudWebhookSnippetCommitLinksHtmlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSnippetCommitLinksSelfIsCopied() {
        final BitbucketCloudWebhookSnippetCommitLinksSelf fixture =
                CommonCatalogFixtures.webhookSnippetCommitLinksSelf();

        assertThat(BitbucketCloudWebhookSnippetCommitLinksSelfBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookSnippetCommitSummaryIsCopied() {
        final BitbucketCloudWebhookSnippetCommitSummary fixture = CommonCatalogFixtures.webhookSnippetCommitSummary();

        assertThat(BitbucketCloudWebhookSnippetCommitSummaryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookTeamIsCopied() {
        final BitbucketCloudWebhookTeam fixture = CommonCatalogFixtures.webhookTeam();

        assertThat(BitbucketCloudWebhookTeamBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookTeamLinksIsCopied() {
        final BitbucketCloudWebhookTeamLinks fixture = CommonCatalogFixtures.webhookTeamLinks();

        assertThat(BitbucketCloudWebhookTeamLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookUserIsCopied() {
        final BitbucketCloudWebhookUser fixture = CommonCatalogFixtures.webhookUser();

        assertThat(BitbucketCloudWebhookUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookUserLinksIsCopied() {
        final BitbucketCloudWebhookUserLinks fixture = CommonCatalogFixtures.webhookUserLinks();

        assertThat(BitbucketCloudWebhookUserLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
