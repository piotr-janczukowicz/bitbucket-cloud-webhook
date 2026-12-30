package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repodeleted;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.BitbucketCloudWebhookEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepository;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookRepoDeletedEvent(
        @Nullable BitbucketCloudWebhookRepository repository,
        @Nullable BitbucketCloudWebhookAccount actor) implements BitbucketCloudWebhookEvent {}
