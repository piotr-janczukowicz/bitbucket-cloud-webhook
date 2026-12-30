package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketCloudWebhookBranchMergeStrategyTest
        extends AbstractOpenStringEnumTest<BitbucketCloudWebhookBranchMergeStrategy> {

    BitbucketCloudWebhookBranchMergeStrategyTest() {
        super(
                BitbucketCloudWebhookBranchMergeStrategy.class,
                BitbucketCloudWebhookBranchMergeStrategy::of,
                BitbucketCloudWebhookBranchMergeStrategy::value,
                "unknown-value",
                BitbucketCloudWebhookBranchMergeStrategy.UNRECOGNIZED);
    }
}
