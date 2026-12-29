package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketCloudWebhookIssueTypeTest extends AbstractOpenStringEnumTest<BitbucketCloudWebhookIssueType> {

    BitbucketCloudWebhookIssueTypeTest() {
        super(
                BitbucketCloudWebhookIssueType.class,
                BitbucketCloudWebhookIssueType::of,
                BitbucketCloudWebhookIssueType::value,
                "unknown-value",
                BitbucketCloudWebhookIssueType.UNRECOGNIZED);
    }
}
