package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repotransfer;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCloudWebhookWorkspaceLinksProjects(
        @Nullable String href, @Nullable String name) {}
