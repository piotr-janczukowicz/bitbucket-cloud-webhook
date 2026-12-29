package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestunapproved;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAccount;
import java.time.Instant;

@Generated
public final class BitbucketCloudWebhookPullrequestUnapprovedApprovalBuilder {

    private Instant date;
    private BitbucketCloudWebhookAccount user;

    private BitbucketCloudWebhookPullrequestUnapprovedApprovalBuilder() {}

    public static BitbucketCloudWebhookPullrequestUnapprovedApprovalBuilder builder() {
        return new BitbucketCloudWebhookPullrequestUnapprovedApprovalBuilder();
    }

    public static BitbucketCloudWebhookPullrequestUnapprovedApprovalBuilder builder(final BitbucketCloudWebhookPullrequestUnapprovedApproval from) {
        return new BitbucketCloudWebhookPullrequestUnapprovedApprovalBuilder()
                .date(from.date())
                .user(from.user());
    }

    public BitbucketCloudWebhookPullrequestUnapprovedApprovalBuilder date(final Instant date) {
        this.date = date;
        return this;
    }

    public BitbucketCloudWebhookPullrequestUnapprovedApprovalBuilder user(final BitbucketCloudWebhookAccount user) {
        this.user = user;
        return this;
    }

    public BitbucketCloudWebhookPullrequestUnapprovedApproval build() {
        return new BitbucketCloudWebhookPullrequestUnapprovedApproval(date, user);
    }
}
