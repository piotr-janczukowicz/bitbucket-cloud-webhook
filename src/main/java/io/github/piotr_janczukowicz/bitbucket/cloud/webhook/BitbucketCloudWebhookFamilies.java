package io.github.piotr_janczukowicz.bitbucket.cloud.webhook;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.issuecommentcreated.BitbucketCloudWebhookIssueCommentCreatedEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.issuecreated.BitbucketCloudWebhookIssueCreatedEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.issueupdated.BitbucketCloudWebhookIssueUpdatedEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pipelinespancreated.BitbucketCloudWebhookPipelineSpanCreatedEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.projectupdated.BitbucketCloudWebhookProjectUpdatedEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestapproved.BitbucketCloudWebhookPullrequestApprovedEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestchangesrequestcreated.BitbucketCloudWebhookPullrequestChangesRequestCreatedEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestchangesrequestremoved.BitbucketCloudWebhookPullrequestChangesRequestRemovedEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcommentcreated.BitbucketCloudWebhookPullrequestCommentCreatedEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcommentdeleted.BitbucketCloudWebhookPullrequestCommentDeletedEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcommentreopened.BitbucketCloudWebhookPullrequestCommentReopenedEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcommentresolved.BitbucketCloudWebhookPullrequestCommentResolvedEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcommentupdated.BitbucketCloudWebhookPullrequestCommentUpdatedEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcreated.BitbucketCloudWebhookPullrequestCreatedEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestfulfilled.BitbucketCloudWebhookPullrequestFulfilledEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestpush.BitbucketCloudWebhookPullrequestPushEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestrejected.BitbucketCloudWebhookPullrequestRejectedEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestunapproved.BitbucketCloudWebhookPullrequestUnapprovedEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestupdated.BitbucketCloudWebhookPullrequestUpdatedEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repocommitcommentcreated.BitbucketCloudWebhookRepoCommitCommentCreatedEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repocommitstatuscreated.BitbucketCloudWebhookRepoCommitStatusCreatedEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repocommitstatusupdated.BitbucketCloudWebhookRepoCommitStatusUpdatedEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repocreated.BitbucketCloudWebhookRepoCreatedEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repodeleted.BitbucketCloudWebhookRepoDeletedEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repofork.BitbucketCloudWebhookRepoForkEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repoimported.BitbucketCloudWebhookRepoImportedEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush.BitbucketCloudWebhookRepoPushEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repotransfer.BitbucketCloudWebhookRepoTransferEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repoupdated.BitbucketCloudWebhookRepoUpdatedEvent;
import io.github.piotr_janczukowicz.webhook.internal.WebhookFamily;
import java.util.Map;

/** The families of webhook events by the value of the {@code X-Event-Key} header; generated. */
final class BitbucketCloudWebhookFamilies {

    static final Map<String, WebhookFamily<BitbucketCloudWebhookEvent>> BY_EVENT = Map.ofEntries(
            Map.entry(
                    "issue:comment_created",
                    WebhookFamily.<BitbucketCloudWebhookEvent>single(
                            BitbucketCloudWebhookIssueCommentCreatedEvent.class)),
            Map.entry(
                    "issue:created",
                    WebhookFamily.<BitbucketCloudWebhookEvent>single(BitbucketCloudWebhookIssueCreatedEvent.class)),
            Map.entry(
                    "issue:updated",
                    WebhookFamily.<BitbucketCloudWebhookEvent>single(BitbucketCloudWebhookIssueUpdatedEvent.class)),
            Map.entry(
                    "pipeline:span_created",
                    WebhookFamily.<BitbucketCloudWebhookEvent>single(
                            BitbucketCloudWebhookPipelineSpanCreatedEvent.class)),
            Map.entry(
                    "project:updated",
                    WebhookFamily.<BitbucketCloudWebhookEvent>single(BitbucketCloudWebhookProjectUpdatedEvent.class)),
            Map.entry(
                    "pullrequest:approved",
                    WebhookFamily.<BitbucketCloudWebhookEvent>single(
                            BitbucketCloudWebhookPullrequestApprovedEvent.class)),
            Map.entry(
                    "pullrequest:changes_request_created",
                    WebhookFamily.<BitbucketCloudWebhookEvent>single(
                            BitbucketCloudWebhookPullrequestChangesRequestCreatedEvent.class)),
            Map.entry(
                    "pullrequest:changes_request_removed",
                    WebhookFamily.<BitbucketCloudWebhookEvent>single(
                            BitbucketCloudWebhookPullrequestChangesRequestRemovedEvent.class)),
            Map.entry(
                    "pullrequest:comment_created",
                    WebhookFamily.<BitbucketCloudWebhookEvent>single(
                            BitbucketCloudWebhookPullrequestCommentCreatedEvent.class)),
            Map.entry(
                    "pullrequest:comment_deleted",
                    WebhookFamily.<BitbucketCloudWebhookEvent>single(
                            BitbucketCloudWebhookPullrequestCommentDeletedEvent.class)),
            Map.entry(
                    "pullrequest:comment_reopened",
                    WebhookFamily.<BitbucketCloudWebhookEvent>single(
                            BitbucketCloudWebhookPullrequestCommentReopenedEvent.class)),
            Map.entry(
                    "pullrequest:comment_resolved",
                    WebhookFamily.<BitbucketCloudWebhookEvent>single(
                            BitbucketCloudWebhookPullrequestCommentResolvedEvent.class)),
            Map.entry(
                    "pullrequest:comment_updated",
                    WebhookFamily.<BitbucketCloudWebhookEvent>single(
                            BitbucketCloudWebhookPullrequestCommentUpdatedEvent.class)),
            Map.entry(
                    "pullrequest:created",
                    WebhookFamily.<BitbucketCloudWebhookEvent>single(
                            BitbucketCloudWebhookPullrequestCreatedEvent.class)),
            Map.entry(
                    "pullrequest:fulfilled",
                    WebhookFamily.<BitbucketCloudWebhookEvent>single(
                            BitbucketCloudWebhookPullrequestFulfilledEvent.class)),
            Map.entry(
                    "pullrequest:push",
                    WebhookFamily.<BitbucketCloudWebhookEvent>single(BitbucketCloudWebhookPullrequestPushEvent.class)),
            Map.entry(
                    "pullrequest:rejected",
                    WebhookFamily.<BitbucketCloudWebhookEvent>single(
                            BitbucketCloudWebhookPullrequestRejectedEvent.class)),
            Map.entry(
                    "pullrequest:unapproved",
                    WebhookFamily.<BitbucketCloudWebhookEvent>single(
                            BitbucketCloudWebhookPullrequestUnapprovedEvent.class)),
            Map.entry(
                    "pullrequest:updated",
                    WebhookFamily.<BitbucketCloudWebhookEvent>single(
                            BitbucketCloudWebhookPullrequestUpdatedEvent.class)),
            Map.entry(
                    "repo:commit_comment_created",
                    WebhookFamily.<BitbucketCloudWebhookEvent>single(
                            BitbucketCloudWebhookRepoCommitCommentCreatedEvent.class)),
            Map.entry(
                    "repo:commit_status_created",
                    WebhookFamily.<BitbucketCloudWebhookEvent>single(
                            BitbucketCloudWebhookRepoCommitStatusCreatedEvent.class)),
            Map.entry(
                    "repo:commit_status_updated",
                    WebhookFamily.<BitbucketCloudWebhookEvent>single(
                            BitbucketCloudWebhookRepoCommitStatusUpdatedEvent.class)),
            Map.entry(
                    "repo:created",
                    WebhookFamily.<BitbucketCloudWebhookEvent>single(BitbucketCloudWebhookRepoCreatedEvent.class)),
            Map.entry(
                    "repo:deleted",
                    WebhookFamily.<BitbucketCloudWebhookEvent>single(BitbucketCloudWebhookRepoDeletedEvent.class)),
            Map.entry(
                    "repo:fork",
                    WebhookFamily.<BitbucketCloudWebhookEvent>single(BitbucketCloudWebhookRepoForkEvent.class)),
            Map.entry(
                    "repo:imported",
                    WebhookFamily.<BitbucketCloudWebhookEvent>single(BitbucketCloudWebhookRepoImportedEvent.class)),
            Map.entry(
                    "repo:push",
                    WebhookFamily.<BitbucketCloudWebhookEvent>single(BitbucketCloudWebhookRepoPushEvent.class)),
            Map.entry(
                    "repo:transfer",
                    WebhookFamily.<BitbucketCloudWebhookEvent>single(BitbucketCloudWebhookRepoTransferEvent.class)),
            Map.entry(
                    "repo:updated",
                    WebhookFamily.<BitbucketCloudWebhookEvent>single(BitbucketCloudWebhookRepoUpdatedEvent.class)));

    private BitbucketCloudWebhookFamilies() {}
}
