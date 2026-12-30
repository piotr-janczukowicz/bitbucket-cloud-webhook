package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestchangesrequestcreated;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import java.time.Instant;

@Generated
public final class BitbucketCloudWebhookPullrequestChangesRequestCreatedChangesRequestBuilder {

    private Instant date;
    private BitbucketCloudWebhookAccount user;

    private BitbucketCloudWebhookPullrequestChangesRequestCreatedChangesRequestBuilder() {}

    public static BitbucketCloudWebhookPullrequestChangesRequestCreatedChangesRequestBuilder builder() {
        return new BitbucketCloudWebhookPullrequestChangesRequestCreatedChangesRequestBuilder();
    }

    public static BitbucketCloudWebhookPullrequestChangesRequestCreatedChangesRequestBuilder builder(final BitbucketCloudWebhookPullrequestChangesRequestCreatedChangesRequest from) {
        return new BitbucketCloudWebhookPullrequestChangesRequestCreatedChangesRequestBuilder()
                .date(from.date())
                .user(from.user());
    }

    public BitbucketCloudWebhookPullrequestChangesRequestCreatedChangesRequestBuilder date(final Instant date) {
        this.date = date;
        return this;
    }

    public BitbucketCloudWebhookPullrequestChangesRequestCreatedChangesRequestBuilder user(final BitbucketCloudWebhookAccount user) {
        this.user = user;
        return this;
    }

    public BitbucketCloudWebhookPullrequestChangesRequestCreatedChangesRequest build() {
        return new BitbucketCloudWebhookPullrequestChangesRequestCreatedChangesRequest(date, user);
    }
}
