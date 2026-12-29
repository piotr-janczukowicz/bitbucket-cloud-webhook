package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestchangesrequestremoved;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import java.time.Instant;

@Generated
public final class BitbucketCloudWebhookPullrequestChangesRequestRemovedChangesRequestBuilder {

    private Instant date;
    private BitbucketCloudWebhookAccount user;

    private BitbucketCloudWebhookPullrequestChangesRequestRemovedChangesRequestBuilder() {}

    public static BitbucketCloudWebhookPullrequestChangesRequestRemovedChangesRequestBuilder builder() {
        return new BitbucketCloudWebhookPullrequestChangesRequestRemovedChangesRequestBuilder();
    }

    public static BitbucketCloudWebhookPullrequestChangesRequestRemovedChangesRequestBuilder builder(final BitbucketCloudWebhookPullrequestChangesRequestRemovedChangesRequest from) {
        return new BitbucketCloudWebhookPullrequestChangesRequestRemovedChangesRequestBuilder()
                .date(from.date())
                .user(from.user());
    }

    public BitbucketCloudWebhookPullrequestChangesRequestRemovedChangesRequestBuilder date(final Instant date) {
        this.date = date;
        return this;
    }

    public BitbucketCloudWebhookPullrequestChangesRequestRemovedChangesRequestBuilder user(final BitbucketCloudWebhookAccount user) {
        this.user = user;
        return this;
    }

    public BitbucketCloudWebhookPullrequestChangesRequestRemovedChangesRequest build() {
        return new BitbucketCloudWebhookPullrequestChangesRequestRemovedChangesRequest(date, user);
    }
}
