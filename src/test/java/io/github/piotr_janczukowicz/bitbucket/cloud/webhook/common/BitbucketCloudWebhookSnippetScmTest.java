package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketCloudWebhookSnippetScmTest extends AbstractOpenStringEnumTest<BitbucketCloudWebhookSnippetScm> {

    BitbucketCloudWebhookSnippetScmTest() {
        super(
                BitbucketCloudWebhookSnippetScm.class,
                BitbucketCloudWebhookSnippetScm::of,
                BitbucketCloudWebhookSnippetScm::value,
                "unknown-value",
                BitbucketCloudWebhookSnippetScm.UNRECOGNIZED);
    }
}
