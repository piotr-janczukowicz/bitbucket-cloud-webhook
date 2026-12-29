package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketCloudWebhookCommitstatusStateTest
        extends AbstractOpenStringEnumTest<BitbucketCloudWebhookCommitstatusState> {

    BitbucketCloudWebhookCommitstatusStateTest() {
        super(
                BitbucketCloudWebhookCommitstatusState.class,
                BitbucketCloudWebhookCommitstatusState::of,
                BitbucketCloudWebhookCommitstatusState::value,
                "unknown-value",
                BitbucketCloudWebhookCommitstatusState.UNRECOGNIZED);
    }
}
