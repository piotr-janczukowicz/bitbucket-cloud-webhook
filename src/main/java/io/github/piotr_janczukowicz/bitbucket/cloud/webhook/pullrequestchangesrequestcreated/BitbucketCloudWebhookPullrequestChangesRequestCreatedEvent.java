package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestchangesrequestcreated;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.BitbucketCloudWebhookEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequest;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepository;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookPullrequestChangesRequestCreatedEvent(
        @Nullable BitbucketCloudWebhookAccount actor,
        @Nullable BitbucketCloudWebhookPullrequest pullrequest,
        @Nullable BitbucketCloudWebhookRepository repository,
        @Nullable BitbucketCloudWebhookPullrequestChangesRequestCreatedChangesRequest changesRequest)
        implements BitbucketCloudWebhookEvent {}
