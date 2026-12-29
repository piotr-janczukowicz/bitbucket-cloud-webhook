package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketCloudWebhookRepositoryForkPolicyTest
        extends AbstractOpenStringEnumTest<BitbucketCloudWebhookRepositoryForkPolicy> {

    BitbucketCloudWebhookRepositoryForkPolicyTest() {
        super(
                BitbucketCloudWebhookRepositoryForkPolicy.class,
                BitbucketCloudWebhookRepositoryForkPolicy::of,
                BitbucketCloudWebhookRepositoryForkPolicy::value,
                "unknown-value",
                BitbucketCloudWebhookRepositoryForkPolicy.UNRECOGNIZED);
    }
}
