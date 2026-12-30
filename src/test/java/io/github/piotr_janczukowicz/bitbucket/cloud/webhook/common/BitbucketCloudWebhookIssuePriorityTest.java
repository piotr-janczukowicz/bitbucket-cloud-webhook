package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketCloudWebhookIssuePriorityTest extends AbstractOpenStringEnumTest<BitbucketCloudWebhookIssuePriority> {

    BitbucketCloudWebhookIssuePriorityTest() {
        super(
                BitbucketCloudWebhookIssuePriority.class,
                BitbucketCloudWebhookIssuePriority::of,
                BitbucketCloudWebhookIssuePriority::value,
                "unknown-value",
                BitbucketCloudWebhookIssuePriority.UNRECOGNIZED);
    }
}
