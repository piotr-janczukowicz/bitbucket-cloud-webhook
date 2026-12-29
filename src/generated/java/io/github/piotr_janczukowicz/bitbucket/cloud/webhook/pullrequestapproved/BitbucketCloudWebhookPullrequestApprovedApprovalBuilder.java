package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestapproved;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import java.time.Instant;

@Generated
public final class BitbucketCloudWebhookPullrequestApprovedApprovalBuilder {

    private Instant date;
    private BitbucketCloudWebhookAccount user;

    private BitbucketCloudWebhookPullrequestApprovedApprovalBuilder() {}

    public static BitbucketCloudWebhookPullrequestApprovedApprovalBuilder builder() {
        return new BitbucketCloudWebhookPullrequestApprovedApprovalBuilder();
    }

    public static BitbucketCloudWebhookPullrequestApprovedApprovalBuilder builder(final BitbucketCloudWebhookPullrequestApprovedApproval from) {
        return new BitbucketCloudWebhookPullrequestApprovedApprovalBuilder()
                .date(from.date())
                .user(from.user());
    }

    public BitbucketCloudWebhookPullrequestApprovedApprovalBuilder date(final Instant date) {
        this.date = date;
        return this;
    }

    public BitbucketCloudWebhookPullrequestApprovedApprovalBuilder user(final BitbucketCloudWebhookAccount user) {
        this.user = user;
        return this;
    }

    public BitbucketCloudWebhookPullrequestApprovedApproval build() {
        return new BitbucketCloudWebhookPullrequestApprovedApproval(date, user);
    }
}
