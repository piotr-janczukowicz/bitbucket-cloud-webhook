package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestrejected;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.BitbucketCloudWebhookEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequest;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepository;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookPullrequestRejectedEvent(
        @Nullable BitbucketCloudWebhookAccount actor,
        @Nullable BitbucketCloudWebhookPullrequest pullrequest,
        @Nullable BitbucketCloudWebhookRepository repository)
        implements BitbucketCloudWebhookEvent {}
