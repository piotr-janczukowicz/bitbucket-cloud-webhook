package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repotransfer;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketCloudWebhookWorkspaceForkingModeTest
        extends AbstractOpenStringEnumTest<BitbucketCloudWebhookWorkspaceForkingMode> {

    BitbucketCloudWebhookWorkspaceForkingModeTest() {
        super(
                BitbucketCloudWebhookWorkspaceForkingMode.class,
                BitbucketCloudWebhookWorkspaceForkingMode::of,
                BitbucketCloudWebhookWorkspaceForkingMode::value,
                "unknown-value",
                BitbucketCloudWebhookWorkspaceForkingMode.UNRECOGNIZED);
    }
}
