package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketCloudWebhookIssueStateTest extends AbstractOpenStringEnumTest<BitbucketCloudWebhookIssueState> {

    BitbucketCloudWebhookIssueStateTest() {
        super(
                BitbucketCloudWebhookIssueState.class,
                BitbucketCloudWebhookIssueState::of,
                BitbucketCloudWebhookIssueState::value,
                "unknown-value",
                BitbucketCloudWebhookIssueState.UNRECOGNIZED);
    }
}
