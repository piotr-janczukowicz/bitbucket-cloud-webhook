package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.List;

final class RepoPushCatalogFixtures {

    private RepoPushCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    static BitbucketCloudWebhookRepoPush webhookRepoPush() {
        return BitbucketCloudWebhookRepoPushBuilder.builder()
                .changes(List.of(webhookRepoPushChange()))
                .build();
    }

    static BitbucketCloudWebhookRepoPushChange webhookRepoPushChange() {
        return BitbucketCloudWebhookRepoPushChangeBuilder.builder()
                .newValue(webhookRepoPushChangeNew())
                .old(webhookRepoPushChangeOld())
                .links(webhookRepoPushChangeLinks())
                .created(true)
                .forced(true)
                .closed(true)
                .commits(List.of(webhookRepoPushChangeCommit()))
                .truncated(true)
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeCommit webhookRepoPushChangeCommit() {
        return BitbucketCloudWebhookRepoPushChangeCommitBuilder.builder()
                .hash("hash")
                .type("type")
                .message("message")
                .author(CommonCatalogFixtures.webhookAuthor())
                .links(webhookRepoPushChangeCommitLinks())
                .date(Instant.parse("2026-01-01T00:00:00Z"))
                .summary(webhookRepoPushChangeCommitSummary())
                .parents(List.of(webhookRepoPushChangeCommitParent()))
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeCommitLinks webhookRepoPushChangeCommitLinks() {
        return BitbucketCloudWebhookRepoPushChangeCommitLinksBuilder.builder()
                .self(webhookRepoPushChangeCommitLinksSelf())
                .html(webhookRepoPushChangeCommitLinksHtml())
                .diff(webhookRepoPushChangeCommitLinksDiff())
                .approve(webhookRepoPushChangeCommitLinksApprove())
                .comments(webhookRepoPushChangeCommitLinksComments())
                .statuses(webhookRepoPushChangeCommitLinksStatuses())
                .patch(webhookRepoPushChangeCommitLinksPatch())
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeCommitLinksApprove webhookRepoPushChangeCommitLinksApprove() {
        return BitbucketCloudWebhookRepoPushChangeCommitLinksApproveBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeCommitLinksComments webhookRepoPushChangeCommitLinksComments() {
        return BitbucketCloudWebhookRepoPushChangeCommitLinksCommentsBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeCommitLinksDiff webhookRepoPushChangeCommitLinksDiff() {
        return BitbucketCloudWebhookRepoPushChangeCommitLinksDiffBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeCommitLinksHtml webhookRepoPushChangeCommitLinksHtml() {
        return BitbucketCloudWebhookRepoPushChangeCommitLinksHtmlBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeCommitLinksPatch webhookRepoPushChangeCommitLinksPatch() {
        return BitbucketCloudWebhookRepoPushChangeCommitLinksPatchBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeCommitLinksSelf webhookRepoPushChangeCommitLinksSelf() {
        return BitbucketCloudWebhookRepoPushChangeCommitLinksSelfBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeCommitLinksStatuses webhookRepoPushChangeCommitLinksStatuses() {
        return BitbucketCloudWebhookRepoPushChangeCommitLinksStatusesBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeCommitParent webhookRepoPushChangeCommitParent() {
        return BitbucketCloudWebhookRepoPushChangeCommitParentBuilder.builder()
                .type("type")
                .hash("hash")
                .links(webhookRepoPushChangeCommitParentLinks())
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeCommitParentLinks webhookRepoPushChangeCommitParentLinks() {
        return BitbucketCloudWebhookRepoPushChangeCommitParentLinksBuilder.builder()
                .self(webhookRepoPushChangeCommitParentLinksSelf())
                .html(webhookRepoPushChangeCommitParentLinksHtml())
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeCommitParentLinksHtml webhookRepoPushChangeCommitParentLinksHtml() {
        return BitbucketCloudWebhookRepoPushChangeCommitParentLinksHtmlBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeCommitParentLinksSelf webhookRepoPushChangeCommitParentLinksSelf() {
        return BitbucketCloudWebhookRepoPushChangeCommitParentLinksSelfBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeCommitSummary webhookRepoPushChangeCommitSummary() {
        return BitbucketCloudWebhookRepoPushChangeCommitSummaryBuilder.builder()
                .type("type")
                .raw("raw")
                .markup("markup")
                .html("html")
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeLinks webhookRepoPushChangeLinks() {
        return BitbucketCloudWebhookRepoPushChangeLinksBuilder.builder()
                .html(webhookRepoPushChangeLinksHtml())
                .diff(webhookRepoPushChangeLinksDiff())
                .commits(webhookRepoPushChangeLinksCommits())
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeLinksCommits webhookRepoPushChangeLinksCommits() {
        return BitbucketCloudWebhookRepoPushChangeLinksCommitsBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeLinksDiff webhookRepoPushChangeLinksDiff() {
        return BitbucketCloudWebhookRepoPushChangeLinksDiffBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeLinksHtml webhookRepoPushChangeLinksHtml() {
        return BitbucketCloudWebhookRepoPushChangeLinksHtmlBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeNew webhookRepoPushChangeNew() {
        return BitbucketCloudWebhookRepoPushChangeNewBuilder.builder()
                .type("type")
                .name("name")
                .target(webhookRepoPushChangeNewTarget())
                .links(webhookRepoPushChangeNewLinks())
                .mergeStrategies(List.of("merge_strategy"))
                .syncStrategies(List.of("sync_strategy"))
                .defaultMergeStrategy("default_merge_strategy")
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeNewLinks webhookRepoPushChangeNewLinks() {
        return BitbucketCloudWebhookRepoPushChangeNewLinksBuilder.builder()
                .self(webhookRepoPushChangeNewLinksSelf())
                .commits(webhookRepoPushChangeNewLinksCommits())
                .html(webhookRepoPushChangeNewLinksHtml())
                .pullrequestCreate(webhookRepoPushChangeNewLinksPullrequestCreate())
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeNewLinksCommits webhookRepoPushChangeNewLinksCommits() {
        return BitbucketCloudWebhookRepoPushChangeNewLinksCommitsBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeNewLinksHtml webhookRepoPushChangeNewLinksHtml() {
        return BitbucketCloudWebhookRepoPushChangeNewLinksHtmlBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeNewLinksPullrequestCreate
            webhookRepoPushChangeNewLinksPullrequestCreate() {
        return BitbucketCloudWebhookRepoPushChangeNewLinksPullrequestCreateBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeNewLinksSelf webhookRepoPushChangeNewLinksSelf() {
        return BitbucketCloudWebhookRepoPushChangeNewLinksSelfBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeNewTarget webhookRepoPushChangeNewTarget() {
        return BitbucketCloudWebhookRepoPushChangeNewTargetBuilder.builder()
                .type("type")
                .hash("hash")
                .author(CommonCatalogFixtures.webhookAuthor())
                .message("message")
                .date(Instant.parse("2026-01-01T00:00:00Z"))
                .parents(List.of(webhookRepoPushChangeNewTargetParent()))
                .links(webhookRepoPushChangeNewTargetLinks())
                .summary(webhookRepoPushChangeNewTargetSummary())
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeNewTargetLinks webhookRepoPushChangeNewTargetLinks() {
        return BitbucketCloudWebhookRepoPushChangeNewTargetLinksBuilder.builder()
                .self(webhookRepoPushChangeNewTargetLinksSelf())
                .html(webhookRepoPushChangeNewTargetLinksHtml())
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeNewTargetLinksHtml webhookRepoPushChangeNewTargetLinksHtml() {
        return BitbucketCloudWebhookRepoPushChangeNewTargetLinksHtmlBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeNewTargetLinksSelf webhookRepoPushChangeNewTargetLinksSelf() {
        return BitbucketCloudWebhookRepoPushChangeNewTargetLinksSelfBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeNewTargetParent webhookRepoPushChangeNewTargetParent() {
        return BitbucketCloudWebhookRepoPushChangeNewTargetParentBuilder.builder()
                .type("type")
                .hash("hash")
                .links(webhookRepoPushChangeNewTargetParentLinks())
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeNewTargetParentLinks webhookRepoPushChangeNewTargetParentLinks() {
        return BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksBuilder.builder()
                .self(webhookRepoPushChangeNewTargetParentLinksSelf())
                .html(webhookRepoPushChangeNewTargetParentLinksHtml())
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksHtml webhookRepoPushChangeNewTargetParentLinksHtml() {
        return BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksHtmlBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksSelf webhookRepoPushChangeNewTargetParentLinksSelf() {
        return BitbucketCloudWebhookRepoPushChangeNewTargetParentLinksSelfBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeNewTargetSummary webhookRepoPushChangeNewTargetSummary() {
        return BitbucketCloudWebhookRepoPushChangeNewTargetSummaryBuilder.builder()
                .type("type")
                .raw("raw")
                .markup("markup")
                .html("html")
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeOld webhookRepoPushChangeOld() {
        return BitbucketCloudWebhookRepoPushChangeOldBuilder.builder()
                .type("type")
                .name("name")
                .target(webhookRepoPushChangeOldTarget())
                .links(webhookRepoPushChangeOldLinks())
                .mergeStrategies(List.of("merge_strategy"))
                .syncStrategies(List.of("sync_strategy"))
                .defaultMergeStrategy("default_merge_strategy")
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeOldLinks webhookRepoPushChangeOldLinks() {
        return BitbucketCloudWebhookRepoPushChangeOldLinksBuilder.builder()
                .self(webhookRepoPushChangeOldLinksSelf())
                .commits(webhookRepoPushChangeOldLinksCommits())
                .html(webhookRepoPushChangeOldLinksHtml())
                .pullrequestCreate(webhookRepoPushChangeOldLinksPullrequestCreate())
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeOldLinksCommits webhookRepoPushChangeOldLinksCommits() {
        return BitbucketCloudWebhookRepoPushChangeOldLinksCommitsBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeOldLinksHtml webhookRepoPushChangeOldLinksHtml() {
        return BitbucketCloudWebhookRepoPushChangeOldLinksHtmlBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeOldLinksPullrequestCreate
            webhookRepoPushChangeOldLinksPullrequestCreate() {
        return BitbucketCloudWebhookRepoPushChangeOldLinksPullrequestCreateBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeOldLinksSelf webhookRepoPushChangeOldLinksSelf() {
        return BitbucketCloudWebhookRepoPushChangeOldLinksSelfBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeOldTarget webhookRepoPushChangeOldTarget() {
        return BitbucketCloudWebhookRepoPushChangeOldTargetBuilder.builder()
                .type("type")
                .hash("hash")
                .author(CommonCatalogFixtures.webhookAuthor())
                .message("message")
                .date(Instant.parse("2026-01-01T00:00:00Z"))
                .parents(List.of(webhookRepoPushChangeOldTargetParent()))
                .links(webhookRepoPushChangeOldTargetLinks())
                .summary(webhookRepoPushChangeOldTargetSummary())
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeOldTargetLinks webhookRepoPushChangeOldTargetLinks() {
        return BitbucketCloudWebhookRepoPushChangeOldTargetLinksBuilder.builder()
                .self(webhookRepoPushChangeOldTargetLinksSelf())
                .html(webhookRepoPushChangeOldTargetLinksHtml())
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeOldTargetLinksHtml webhookRepoPushChangeOldTargetLinksHtml() {
        return BitbucketCloudWebhookRepoPushChangeOldTargetLinksHtmlBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeOldTargetLinksSelf webhookRepoPushChangeOldTargetLinksSelf() {
        return BitbucketCloudWebhookRepoPushChangeOldTargetLinksSelfBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeOldTargetParent webhookRepoPushChangeOldTargetParent() {
        return BitbucketCloudWebhookRepoPushChangeOldTargetParentBuilder.builder()
                .type("type")
                .hash("hash")
                .links(webhookRepoPushChangeOldTargetParentLinks())
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeOldTargetParentLinks webhookRepoPushChangeOldTargetParentLinks() {
        return BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksBuilder.builder()
                .self(webhookRepoPushChangeOldTargetParentLinksSelf())
                .html(webhookRepoPushChangeOldTargetParentLinksHtml())
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksHtml webhookRepoPushChangeOldTargetParentLinksHtml() {
        return BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksHtmlBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksSelf webhookRepoPushChangeOldTargetParentLinksSelf() {
        return BitbucketCloudWebhookRepoPushChangeOldTargetParentLinksSelfBuilder.builder()
                .href("href")
                .build();
    }

    static BitbucketCloudWebhookRepoPushChangeOldTargetSummary webhookRepoPushChangeOldTargetSummary() {
        return BitbucketCloudWebhookRepoPushChangeOldTargetSummaryBuilder.builder()
                .type("type")
                .raw("raw")
                .markup("markup")
                .html("html")
                .build();
    }

    static BitbucketCloudWebhookRepoPushEvent webhookRepoPushEvent() {
        return BitbucketCloudWebhookRepoPushEventBuilder.builder()
                .actor(CommonCatalogFixtures.webhookAppUser())
                .repository(CommonCatalogFixtures.webhookRepository())
                .push(webhookRepoPush())
                .build();
    }
}
