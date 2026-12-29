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

public sealed interface BitbucketCloudWebhookEvent
        permits BitbucketCloudWebhookIssueCommentCreatedEvent,
                BitbucketCloudWebhookIssueCreatedEvent,
                BitbucketCloudWebhookIssueUpdatedEvent,
                BitbucketCloudWebhookPipelineSpanCreatedEvent,
                BitbucketCloudWebhookProjectUpdatedEvent,
                BitbucketCloudWebhookPullrequestApprovedEvent,
                BitbucketCloudWebhookPullrequestChangesRequestCreatedEvent,
                BitbucketCloudWebhookPullrequestChangesRequestRemovedEvent,
                BitbucketCloudWebhookPullrequestCommentCreatedEvent,
                BitbucketCloudWebhookPullrequestCommentDeletedEvent,
                BitbucketCloudWebhookPullrequestCommentReopenedEvent,
                BitbucketCloudWebhookPullrequestCommentResolvedEvent,
                BitbucketCloudWebhookPullrequestCommentUpdatedEvent,
                BitbucketCloudWebhookPullrequestCreatedEvent,
                BitbucketCloudWebhookPullrequestFulfilledEvent,
                BitbucketCloudWebhookPullrequestPushEvent,
                BitbucketCloudWebhookPullrequestRejectedEvent,
                BitbucketCloudWebhookPullrequestUnapprovedEvent,
                BitbucketCloudWebhookPullrequestUpdatedEvent,
                BitbucketCloudWebhookRepoCommitCommentCreatedEvent,
                BitbucketCloudWebhookRepoCommitStatusCreatedEvent,
                BitbucketCloudWebhookRepoCommitStatusUpdatedEvent,
                BitbucketCloudWebhookRepoCreatedEvent,
                BitbucketCloudWebhookRepoDeletedEvent,
                BitbucketCloudWebhookRepoForkEvent,
                BitbucketCloudWebhookRepoImportedEvent,
                BitbucketCloudWebhookRepoPushEvent,
                BitbucketCloudWebhookRepoTransferEvent,
                BitbucketCloudWebhookRepoUpdatedEvent,
                BitbucketCloudWebhookUnknownEvent {}
