package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class CommonCatalogFixtures {

    private CommonCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static BitbucketCloudWebhookAccountLinks webhookAccountLinks() {
        return BitbucketCloudWebhookAccountLinksBuilder.builder()
                .avatar(webhookLink())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCloudWebhookAppUser webhookAppUser() {
        return BitbucketCloudWebhookAppUserBuilder.builder()
                .type("app_user")
                .links(webhookAccountLinks())
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .displayName("display_name")
                .uuid("uuid")
                .accountId("account_id")
                .accountStatus("account_status")
                .kind("kind")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCloudWebhookAuthor webhookAuthor() {
        return BitbucketCloudWebhookAuthorBuilder.builder()
                .type("type")
                .raw("raw")
                .user(webhookAppUser())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCloudWebhookBranch webhookBranch() {
        return BitbucketCloudWebhookBranchBuilder.builder()
                .type("type")
                .links(webhookBranchLinks())
                .name("name")
                .mergeStrategies(List.of(BitbucketCloudWebhookBranchMergeStrategy.MERGE_COMMIT))
                .defaultMergeStrategy("default_merge_strategy")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCloudWebhookBranchLinks webhookBranchLinks() {
        return BitbucketCloudWebhookBranchLinksBuilder.builder()
                .self(webhookBranchLinksSelf())
                .commits(webhookBranchLinksCommits())
                .html(webhookBranchLinksHtml())
                .build();
    }

    public static BitbucketCloudWebhookBranchLinksCommits webhookBranchLinksCommits() {
        return BitbucketCloudWebhookBranchLinksCommitsBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookBranchLinksHtml webhookBranchLinksHtml() {
        return BitbucketCloudWebhookBranchLinksHtmlBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookBranchLinksSelf webhookBranchLinksSelf() {
        return BitbucketCloudWebhookBranchLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookCommentResolution webhookCommentResolution() {
        return BitbucketCloudWebhookCommentResolutionBuilder.builder()
                .type("type")
                .user(webhookAppUser())
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCloudWebhookCommit webhookCommit() {
        return BitbucketCloudWebhookCommitBuilder.builder()
                .type("commit")
                .hash("0000000")
                .date(Instant.parse("2026-01-01T00:00:00Z"))
                .author(webhookAuthor())
                .committer(webhookCommitter())
                .message("message")
                .summary(webhookCommitSummary())
                .parents(List.of())
                .participants(List.of(webhookParticipant()))
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCloudWebhookCommitComment webhookCommitComment() {
        return BitbucketCloudWebhookCommitCommentBuilder.builder()
                .type("commit_comment")
                .id(3_000_000_000L)
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .content(webhookCommitCommentContent())
                .user(webhookAppUser())
                .deleted(true)
                .inline(webhookCommitCommentInline())
                .links(webhookCommitCommentLinks())
                .commit(webhookCommit())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCloudWebhookCommitCommentContent webhookCommitCommentContent() {
        return BitbucketCloudWebhookCommitCommentContentBuilder.builder()
                .raw("raw")
                .markup(BitbucketCloudWebhookCommitCommentContentMarkup.MARKDOWN)
                .html("html")
                .type("type")
                .build();
    }

    public static BitbucketCloudWebhookCommitCommentInline webhookCommitCommentInline() {
        return BitbucketCloudWebhookCommitCommentInlineBuilder.builder()
                .from(1)
                .to(1)
                .startFrom(1)
                .startTo(1)
                .path("path")
                .build();
    }

    public static BitbucketCloudWebhookCommitCommentLinks webhookCommitCommentLinks() {
        return BitbucketCloudWebhookCommitCommentLinksBuilder.builder()
                .self(webhookCommitCommentLinksSelf())
                .html(webhookCommitCommentLinksHtml())
                .code(webhookCommitCommentLinksCode())
                .build();
    }

    public static BitbucketCloudWebhookCommitCommentLinksCode webhookCommitCommentLinksCode() {
        return BitbucketCloudWebhookCommitCommentLinksCodeBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookCommitCommentLinksHtml webhookCommitCommentLinksHtml() {
        return BitbucketCloudWebhookCommitCommentLinksHtmlBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookCommitCommentLinksSelf webhookCommitCommentLinksSelf() {
        return BitbucketCloudWebhookCommitCommentLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookCommitSummary webhookCommitSummary() {
        return BitbucketCloudWebhookCommitSummaryBuilder.builder()
                .raw("raw")
                .markup(BitbucketCloudWebhookCommitSummaryMarkup.MARKDOWN)
                .html("html")
                .build();
    }

    public static BitbucketCloudWebhookCommitstatus webhookCommitstatus() {
        return BitbucketCloudWebhookCommitstatusBuilder.builder()
                .type("type")
                .links(webhookCommitstatusLinks())
                .key("key")
                .refname("refname")
                .url("url")
                .state(BitbucketCloudWebhookCommitstatusState.FAILED)
                .name("name")
                .description("description")
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCloudWebhookCommitstatusLinks webhookCommitstatusLinks() {
        return BitbucketCloudWebhookCommitstatusLinksBuilder.builder()
                .self(webhookCommitstatusLinksSelf())
                .commit(webhookCommitstatusLinksCommit())
                .build();
    }

    public static BitbucketCloudWebhookCommitstatusLinksCommit webhookCommitstatusLinksCommit() {
        return BitbucketCloudWebhookCommitstatusLinksCommitBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookCommitstatusLinksSelf webhookCommitstatusLinksSelf() {
        return BitbucketCloudWebhookCommitstatusLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookCommitter webhookCommitter() {
        return BitbucketCloudWebhookCommitterBuilder.builder()
                .type("type")
                .raw("raw")
                .user(webhookAppUser())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCloudWebhookIssue webhookIssue() {
        return BitbucketCloudWebhookIssueBuilder.builder()
                .id(3_000_000_000L)
                .component("component")
                .title("title")
                .content(webhookIssueContent())
                .priority(BitbucketCloudWebhookIssuePriority.TRIVIAL)
                .state(BitbucketCloudWebhookIssueState.SUBMITTED)
                .type(BitbucketCloudWebhookIssueType.BUG)
                .milestone(webhookIssueMilestone())
                .version(webhookIssueVersion())
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .links(webhookIssueLinks())
                .build();
    }

    public static BitbucketCloudWebhookIssueComment webhookIssueComment() {
        return BitbucketCloudWebhookIssueCommentBuilder.builder()
                .type("issue_comment")
                .id(3_000_000_000L)
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .content(webhookIssueCommentContent())
                .user(webhookAppUser())
                .deleted(true)
                .parent(webhookCommitComment())
                .inline(webhookIssueCommentInline())
                .links(webhookIssueCommentLinks())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCloudWebhookIssueCommentContent webhookIssueCommentContent() {
        return BitbucketCloudWebhookIssueCommentContentBuilder.builder()
                .raw("raw")
                .markup(BitbucketCloudWebhookIssueCommentContentMarkup.MARKDOWN)
                .html("html")
                .type("type")
                .build();
    }

    public static BitbucketCloudWebhookIssueCommentInline webhookIssueCommentInline() {
        return BitbucketCloudWebhookIssueCommentInlineBuilder.builder()
                .from(1)
                .to(1)
                .startFrom(1)
                .startTo(1)
                .path("path")
                .build();
    }

    public static BitbucketCloudWebhookIssueCommentLinks webhookIssueCommentLinks() {
        return BitbucketCloudWebhookIssueCommentLinksBuilder.builder()
                .self(webhookIssueCommentLinksSelf())
                .html(webhookIssueCommentLinksHtml())
                .code(webhookIssueCommentLinksCode())
                .build();
    }

    public static BitbucketCloudWebhookIssueCommentLinksCode webhookIssueCommentLinksCode() {
        return BitbucketCloudWebhookIssueCommentLinksCodeBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookIssueCommentLinksHtml webhookIssueCommentLinksHtml() {
        return BitbucketCloudWebhookIssueCommentLinksHtmlBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookIssueCommentLinksSelf webhookIssueCommentLinksSelf() {
        return BitbucketCloudWebhookIssueCommentLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookIssueContent webhookIssueContent() {
        return BitbucketCloudWebhookIssueContentBuilder.builder()
                .raw("raw")
                .html("html")
                .markup("markup")
                .build();
    }

    public static BitbucketCloudWebhookIssueLinks webhookIssueLinks() {
        return BitbucketCloudWebhookIssueLinksBuilder.builder()
                .self(webhookIssueLinksSelf())
                .html(webhookIssueLinksHtml())
                .build();
    }

    public static BitbucketCloudWebhookIssueLinksHtml webhookIssueLinksHtml() {
        return BitbucketCloudWebhookIssueLinksHtmlBuilder.builder().href("href").build();
    }

    public static BitbucketCloudWebhookIssueLinksSelf webhookIssueLinksSelf() {
        return BitbucketCloudWebhookIssueLinksSelfBuilder.builder().href("href").build();
    }

    public static BitbucketCloudWebhookIssueMilestone webhookIssueMilestone() {
        return BitbucketCloudWebhookIssueMilestoneBuilder.builder().name("name").build();
    }

    public static BitbucketCloudWebhookIssueVersion webhookIssueVersion() {
        return BitbucketCloudWebhookIssueVersionBuilder.builder().name("name").build();
    }

    public static BitbucketCloudWebhookLink webhookLink() {
        return BitbucketCloudWebhookLinkBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookParticipant webhookParticipant() {
        return BitbucketCloudWebhookParticipantBuilder.builder()
                .type("type")
                .user(webhookAppUser())
                .role(BitbucketCloudWebhookParticipantRole.PARTICIPANT)
                .approved(true)
                .state(BitbucketCloudWebhookParticipantState.APPROVED)
                .participatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCloudWebhookProject webhookProject() {
        return BitbucketCloudWebhookProjectBuilder.builder()
                .type("type")
                .links(webhookProjectLinks())
                .uuid("uuid")
                .key("key")
                .owner(webhookTeam())
                .name("name")
                .description("description")
                .isPrivate(true)
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .hasPubliclyVisibleRepos(true)
                .enforcedSignedCommits(true)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCloudWebhookProjectLinks webhookProjectLinks() {
        return BitbucketCloudWebhookProjectLinksBuilder.builder()
                .html(webhookProjectLinksHtml())
                .avatar(webhookProjectLinksAvatar())
                .self(webhookProjectLinksSelf())
                .build();
    }

    public static BitbucketCloudWebhookProjectLinksAvatar webhookProjectLinksAvatar() {
        return BitbucketCloudWebhookProjectLinksAvatarBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookProjectLinksHtml webhookProjectLinksHtml() {
        return BitbucketCloudWebhookProjectLinksHtmlBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookProjectLinksSelf webhookProjectLinksSelf() {
        return BitbucketCloudWebhookProjectLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookPullrequest webhookPullrequest() {
        return BitbucketCloudWebhookPullrequestBuilder.builder()
                .type("type")
                .links(webhookPullrequestLinks())
                .id(3_000_000_000L)
                .title("title")
                .rendered(webhookPullrequestRendered())
                .summary(webhookPullrequestSummary())
                .state(BitbucketCloudWebhookPullrequestState.OPEN)
                .author(webhookAppUser())
                .source(webhookPullrequestEndpoint())
                .destination(webhookPullrequestEndpoint())
                .mergeCommit(webhookPullrequestMergeCommit())
                .commentCount(1)
                .taskCount(1)
                .closeSourceBranch(true)
                .closedBy(webhookAppUser())
                .reason("reason")
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .closedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .reviewers(List.of(webhookAppUser()))
                .participants(List.of(webhookParticipant()))
                .draft(true)
                .queued(true)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCloudWebhookPullrequestComment webhookPullrequestComment() {
        return BitbucketCloudWebhookPullrequestCommentBuilder.builder()
                .type("pullrequest_comment")
                .id(3_000_000_000L)
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .content(webhookPullrequestCommentContent())
                .user(webhookAppUser())
                .deleted(true)
                .parent(webhookCommitComment())
                .inline(webhookPullrequestCommentInline())
                .links(webhookPullrequestCommentLinks())
                .pullrequest(webhookPullrequest())
                .resolution(webhookCommentResolution())
                .pending(true)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCloudWebhookPullrequestCommentContent webhookPullrequestCommentContent() {
        return BitbucketCloudWebhookPullrequestCommentContentBuilder.builder()
                .raw("raw")
                .markup(BitbucketCloudWebhookPullrequestCommentContentMarkup.MARKDOWN)
                .html("html")
                .type("type")
                .build();
    }

    public static BitbucketCloudWebhookPullrequestCommentInline webhookPullrequestCommentInline() {
        return BitbucketCloudWebhookPullrequestCommentInlineBuilder.builder()
                .from(1)
                .to(1)
                .startFrom(1)
                .startTo(1)
                .path("path")
                .build();
    }

    public static BitbucketCloudWebhookPullrequestCommentLinks webhookPullrequestCommentLinks() {
        return BitbucketCloudWebhookPullrequestCommentLinksBuilder.builder()
                .self(webhookPullrequestCommentLinksSelf())
                .html(webhookPullrequestCommentLinksHtml())
                .code(webhookPullrequestCommentLinksCode())
                .build();
    }

    public static BitbucketCloudWebhookPullrequestCommentLinksCode webhookPullrequestCommentLinksCode() {
        return BitbucketCloudWebhookPullrequestCommentLinksCodeBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookPullrequestCommentLinksHtml webhookPullrequestCommentLinksHtml() {
        return BitbucketCloudWebhookPullrequestCommentLinksHtmlBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookPullrequestCommentLinksSelf webhookPullrequestCommentLinksSelf() {
        return BitbucketCloudWebhookPullrequestCommentLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookPullrequestEndpoint webhookPullrequestEndpoint() {
        return BitbucketCloudWebhookPullrequestEndpointBuilder.builder()
                .repository(webhookRepository())
                .branch(webhookPullrequestEndpointBranch())
                .commit(webhookPullrequestEndpointCommit())
                .build();
    }

    public static BitbucketCloudWebhookPullrequestEndpointBranch webhookPullrequestEndpointBranch() {
        return BitbucketCloudWebhookPullrequestEndpointBranchBuilder.builder()
                .name("name")
                .mergeStrategies(List.of(BitbucketCloudWebhookPullrequestEndpointBranchMergeStrategy.MERGE_COMMIT))
                .defaultMergeStrategy("default_merge_strategy")
                .syncStrategies(List.of("sync_strategy"))
                .build();
    }

    public static BitbucketCloudWebhookPullrequestEndpointCommit webhookPullrequestEndpointCommit() {
        return BitbucketCloudWebhookPullrequestEndpointCommitBuilder.builder()
                .hash("0000000")
                .type("type")
                .links(webhookPullrequestEndpointCommitLinks())
                .build();
    }

    public static BitbucketCloudWebhookPullrequestEndpointCommitLinks webhookPullrequestEndpointCommitLinks() {
        return BitbucketCloudWebhookPullrequestEndpointCommitLinksBuilder.builder()
                .self(webhookPullrequestEndpointCommitLinksSelf())
                .html(webhookPullrequestEndpointCommitLinksHtml())
                .build();
    }

    public static BitbucketCloudWebhookPullrequestEndpointCommitLinksHtml webhookPullrequestEndpointCommitLinksHtml() {
        return BitbucketCloudWebhookPullrequestEndpointCommitLinksHtmlBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookPullrequestEndpointCommitLinksSelf webhookPullrequestEndpointCommitLinksSelf() {
        return BitbucketCloudWebhookPullrequestEndpointCommitLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookPullrequestLinks webhookPullrequestLinks() {
        return BitbucketCloudWebhookPullrequestLinksBuilder.builder()
                .self(webhookPullrequestLinksSelf())
                .html(webhookPullrequestLinksHtml())
                .commits(webhookPullrequestLinksCommits())
                .approve(webhookPullrequestLinksApprove())
                .diff(webhookPullrequestLinksDiff())
                .diffstat(webhookPullrequestLinksDiffstat())
                .comments(webhookPullrequestLinksComments())
                .activity(webhookPullrequestLinksActivity())
                .merge(webhookPullrequestLinksMerge())
                .decline(webhookPullrequestLinksDecline())
                .mergeabilityChecks(webhookPullrequestLinksMergeabilityChecks())
                .requestChanges(webhookPullrequestLinksRequestChanges())
                .statuses(webhookPullrequestLinksStatuses())
                .build();
    }

    public static BitbucketCloudWebhookPullrequestLinksActivity webhookPullrequestLinksActivity() {
        return BitbucketCloudWebhookPullrequestLinksActivityBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookPullrequestLinksApprove webhookPullrequestLinksApprove() {
        return BitbucketCloudWebhookPullrequestLinksApproveBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookPullrequestLinksComments webhookPullrequestLinksComments() {
        return BitbucketCloudWebhookPullrequestLinksCommentsBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookPullrequestLinksCommits webhookPullrequestLinksCommits() {
        return BitbucketCloudWebhookPullrequestLinksCommitsBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookPullrequestLinksDecline webhookPullrequestLinksDecline() {
        return BitbucketCloudWebhookPullrequestLinksDeclineBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookPullrequestLinksDiff webhookPullrequestLinksDiff() {
        return BitbucketCloudWebhookPullrequestLinksDiffBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookPullrequestLinksDiffstat webhookPullrequestLinksDiffstat() {
        return BitbucketCloudWebhookPullrequestLinksDiffstatBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookPullrequestLinksHtml webhookPullrequestLinksHtml() {
        return BitbucketCloudWebhookPullrequestLinksHtmlBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookPullrequestLinksMerge webhookPullrequestLinksMerge() {
        return BitbucketCloudWebhookPullrequestLinksMergeBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookPullrequestLinksMergeabilityChecks webhookPullrequestLinksMergeabilityChecks() {
        return BitbucketCloudWebhookPullrequestLinksMergeabilityChecksBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookPullrequestLinksRequestChanges webhookPullrequestLinksRequestChanges() {
        return BitbucketCloudWebhookPullrequestLinksRequestChangesBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookPullrequestLinksSelf webhookPullrequestLinksSelf() {
        return BitbucketCloudWebhookPullrequestLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookPullrequestLinksStatuses webhookPullrequestLinksStatuses() {
        return BitbucketCloudWebhookPullrequestLinksStatusesBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookPullrequestMergeCommit webhookPullrequestMergeCommit() {
        return BitbucketCloudWebhookPullrequestMergeCommitBuilder.builder()
                .hash("0000000")
                .type("type")
                .links(webhookPullrequestMergeCommitLinks())
                .build();
    }

    public static BitbucketCloudWebhookPullrequestMergeCommitLinks webhookPullrequestMergeCommitLinks() {
        return BitbucketCloudWebhookPullrequestMergeCommitLinksBuilder.builder()
                .self(webhookPullrequestMergeCommitLinksSelf())
                .html(webhookPullrequestMergeCommitLinksHtml())
                .build();
    }

    public static BitbucketCloudWebhookPullrequestMergeCommitLinksHtml webhookPullrequestMergeCommitLinksHtml() {
        return BitbucketCloudWebhookPullrequestMergeCommitLinksHtmlBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookPullrequestMergeCommitLinksSelf webhookPullrequestMergeCommitLinksSelf() {
        return BitbucketCloudWebhookPullrequestMergeCommitLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookPullrequestRendered webhookPullrequestRendered() {
        return BitbucketCloudWebhookPullrequestRenderedBuilder.builder()
                .title(webhookPullrequestRenderedTitle())
                .description(webhookPullrequestRenderedDescription())
                .reason(webhookPullrequestRenderedReason())
                .build();
    }

    public static BitbucketCloudWebhookPullrequestRenderedDescription webhookPullrequestRenderedDescription() {
        return BitbucketCloudWebhookPullrequestRenderedDescriptionBuilder.builder()
                .raw("raw")
                .markup(BitbucketCloudWebhookPullrequestRenderedDescriptionMarkup.MARKDOWN)
                .html("html")
                .type("type")
                .build();
    }

    public static BitbucketCloudWebhookPullrequestRenderedReason webhookPullrequestRenderedReason() {
        return BitbucketCloudWebhookPullrequestRenderedReasonBuilder.builder()
                .raw("raw")
                .markup(BitbucketCloudWebhookPullrequestRenderedReasonMarkup.MARKDOWN)
                .html("html")
                .build();
    }

    public static BitbucketCloudWebhookPullrequestRenderedTitle webhookPullrequestRenderedTitle() {
        return BitbucketCloudWebhookPullrequestRenderedTitleBuilder.builder()
                .raw("raw")
                .markup(BitbucketCloudWebhookPullrequestRenderedTitleMarkup.MARKDOWN)
                .html("html")
                .type("type")
                .build();
    }

    public static BitbucketCloudWebhookPullrequestSummary webhookPullrequestSummary() {
        return BitbucketCloudWebhookPullrequestSummaryBuilder.builder()
                .raw("raw")
                .markup(BitbucketCloudWebhookPullrequestSummaryMarkup.MARKDOWN)
                .html("html")
                .type("type")
                .build();
    }

    public static BitbucketCloudWebhookRepository webhookRepository() {
        return BitbucketCloudWebhookRepositoryBuilder.builder()
                .type("type")
                .links(webhookRepositoryLinks())
                .uuid("uuid")
                .fullName("full_name")
                .isPrivate(true)
                .scm(BitbucketCloudWebhookRepositoryScm.GIT)
                .owner(webhookAppUser())
                .name("name")
                .description("description")
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .size(3_000_000_000L)
                .language("language")
                .hasIssues(true)
                .hasWiki(true)
                .forkPolicy(BitbucketCloudWebhookRepositoryForkPolicy.ALLOW_FORKS)
                .enforcedSignedCommits(true)
                .project(webhookProject())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCloudWebhookRepositoryLinks webhookRepositoryLinks() {
        return BitbucketCloudWebhookRepositoryLinksBuilder.builder()
                .self(webhookRepositoryLinksSelf())
                .html(webhookRepositoryLinksHtml())
                .avatar(webhookRepositoryLinksAvatar())
                .pullrequests(webhookRepositoryLinksPullrequests())
                .commits(webhookRepositoryLinksCommits())
                .forks(webhookRepositoryLinksForks())
                .watchers(webhookRepositoryLinksWatchers())
                .downloads(webhookRepositoryLinksDownloads())
                .cloneValue(List.of(webhookRepositoryLinksClone()))
                .hooks(webhookRepositoryLinksHooks())
                .branches(webhookRepositoryLinksBranches())
                .source(webhookRepositoryLinksSource())
                .tags(webhookRepositoryLinksTags())
                .build();
    }

    public static BitbucketCloudWebhookRepositoryLinksAvatar webhookRepositoryLinksAvatar() {
        return BitbucketCloudWebhookRepositoryLinksAvatarBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookRepositoryLinksBranches webhookRepositoryLinksBranches() {
        return BitbucketCloudWebhookRepositoryLinksBranchesBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookRepositoryLinksClone webhookRepositoryLinksClone() {
        return BitbucketCloudWebhookRepositoryLinksCloneBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookRepositoryLinksCommits webhookRepositoryLinksCommits() {
        return BitbucketCloudWebhookRepositoryLinksCommitsBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookRepositoryLinksDownloads webhookRepositoryLinksDownloads() {
        return BitbucketCloudWebhookRepositoryLinksDownloadsBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookRepositoryLinksForks webhookRepositoryLinksForks() {
        return BitbucketCloudWebhookRepositoryLinksForksBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookRepositoryLinksHooks webhookRepositoryLinksHooks() {
        return BitbucketCloudWebhookRepositoryLinksHooksBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookRepositoryLinksHtml webhookRepositoryLinksHtml() {
        return BitbucketCloudWebhookRepositoryLinksHtmlBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookRepositoryLinksPullrequests webhookRepositoryLinksPullrequests() {
        return BitbucketCloudWebhookRepositoryLinksPullrequestsBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookRepositoryLinksSelf webhookRepositoryLinksSelf() {
        return BitbucketCloudWebhookRepositoryLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookRepositoryLinksSource webhookRepositoryLinksSource() {
        return BitbucketCloudWebhookRepositoryLinksSourceBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookRepositoryLinksTags webhookRepositoryLinksTags() {
        return BitbucketCloudWebhookRepositoryLinksTagsBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookRepositoryLinksWatchers webhookRepositoryLinksWatchers() {
        return BitbucketCloudWebhookRepositoryLinksWatchersBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookSnippet webhookSnippet() {
        return BitbucketCloudWebhookSnippetBuilder.builder()
                .type("type")
                .id(3_000_000_000L)
                .title("title")
                .scm(BitbucketCloudWebhookSnippetScm.GIT)
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedOn(Instant.parse("2026-01-01T00:00:00Z"))
                .owner(webhookAppUser())
                .creator(webhookAppUser())
                .isPrivate(true)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCloudWebhookSnippetCommit webhookSnippetCommit() {
        return BitbucketCloudWebhookSnippetCommitBuilder.builder()
                .type("snippet_commit")
                .hash("0000000")
                .date(Instant.parse("2026-01-01T00:00:00Z"))
                .author(webhookAuthor())
                .committer(webhookCommitter())
                .message("message")
                .summary(webhookSnippetCommitSummary())
                .parents(List.of(webhookCommit()))
                .links(webhookSnippetCommitLinks())
                .snippet(webhookSnippet())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCloudWebhookSnippetCommitLinks webhookSnippetCommitLinks() {
        return BitbucketCloudWebhookSnippetCommitLinksBuilder.builder()
                .self(webhookSnippetCommitLinksSelf())
                .html(webhookSnippetCommitLinksHtml())
                .diff(webhookSnippetCommitLinksDiff())
                .build();
    }

    public static BitbucketCloudWebhookSnippetCommitLinksDiff webhookSnippetCommitLinksDiff() {
        return BitbucketCloudWebhookSnippetCommitLinksDiffBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookSnippetCommitLinksHtml webhookSnippetCommitLinksHtml() {
        return BitbucketCloudWebhookSnippetCommitLinksHtmlBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookSnippetCommitLinksSelf webhookSnippetCommitLinksSelf() {
        return BitbucketCloudWebhookSnippetCommitLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketCloudWebhookSnippetCommitSummary webhookSnippetCommitSummary() {
        return BitbucketCloudWebhookSnippetCommitSummaryBuilder.builder()
                .raw("raw")
                .markup(BitbucketCloudWebhookSnippetCommitSummaryMarkup.MARKDOWN)
                .html("html")
                .build();
    }

    public static BitbucketCloudWebhookTeam webhookTeam() {
        return BitbucketCloudWebhookTeamBuilder.builder()
                .type("team")
                .links(webhookTeamLinks())
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .displayName("display_name")
                .uuid("uuid")
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCloudWebhookTeamLinks webhookTeamLinks() {
        return BitbucketCloudWebhookTeamLinksBuilder.builder()
                .avatar(webhookLink())
                .self(webhookLink())
                .html(webhookLink())
                .members(webhookLink())
                .projects(webhookLink())
                .repositories(webhookLink())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCloudWebhookUser webhookUser() {
        return BitbucketCloudWebhookUserBuilder.builder()
                .type("user")
                .links(webhookUserLinks())
                .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                .displayName("display_name")
                .uuid("uuid")
                .accountId("account_id")
                .accountStatus("account_status")
                .has2faEnabled(true)
                .nickname("nickname")
                .isStaff(true)
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketCloudWebhookUserLinks webhookUserLinks() {
        return BitbucketCloudWebhookUserLinksBuilder.builder()
                .avatar(webhookLink())
                .self(webhookLink())
                .html(webhookLink())
                .repositories(webhookLink())
                .additionalProperties(Map.of())
                .build();
    }
}
