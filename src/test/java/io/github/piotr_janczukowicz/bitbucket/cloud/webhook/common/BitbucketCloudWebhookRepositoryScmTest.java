package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketCloudWebhookRepositoryScmTest extends AbstractOpenStringEnumTest<BitbucketCloudWebhookRepositoryScm> {

    BitbucketCloudWebhookRepositoryScmTest() {
        super(
                BitbucketCloudWebhookRepositoryScm.class,
                BitbucketCloudWebhookRepositoryScm::of,
                BitbucketCloudWebhookRepositoryScm::value,
                "unknown-value",
                BitbucketCloudWebhookRepositoryScm.UNRECOGNIZED);
    }
}
