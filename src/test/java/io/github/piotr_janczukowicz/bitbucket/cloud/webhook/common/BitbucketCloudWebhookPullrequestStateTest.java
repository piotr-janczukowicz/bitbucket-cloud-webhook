package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketCloudWebhookPullrequestStateTest
        extends AbstractOpenStringEnumTest<BitbucketCloudWebhookPullrequestState> {

    BitbucketCloudWebhookPullrequestStateTest() {
        super(
                BitbucketCloudWebhookPullrequestState.class,
                BitbucketCloudWebhookPullrequestState::of,
                BitbucketCloudWebhookPullrequestState::value,
                "unknown-value",
                BitbucketCloudWebhookPullrequestState.UNRECOGNIZED);
    }
}
