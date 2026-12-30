package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketCloudWebhookPullrequestEndpointBranchMergeStrategyTest
        extends AbstractOpenStringEnumTest<BitbucketCloudWebhookPullrequestEndpointBranchMergeStrategy> {

    BitbucketCloudWebhookPullrequestEndpointBranchMergeStrategyTest() {
        super(
                BitbucketCloudWebhookPullrequestEndpointBranchMergeStrategy.class,
                BitbucketCloudWebhookPullrequestEndpointBranchMergeStrategy::of,
                BitbucketCloudWebhookPullrequestEndpointBranchMergeStrategy::value,
                "unknown-value",
                BitbucketCloudWebhookPullrequestEndpointBranchMergeStrategy.UNRECOGNIZED);
    }
}
