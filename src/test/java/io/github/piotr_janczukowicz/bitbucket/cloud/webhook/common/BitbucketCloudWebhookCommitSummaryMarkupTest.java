package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketCloudWebhookCommitSummaryMarkupTest
        extends AbstractOpenStringEnumTest<BitbucketCloudWebhookCommitSummaryMarkup> {

    BitbucketCloudWebhookCommitSummaryMarkupTest() {
        super(
                BitbucketCloudWebhookCommitSummaryMarkup.class,
                BitbucketCloudWebhookCommitSummaryMarkup::of,
                BitbucketCloudWebhookCommitSummaryMarkup::value,
                "unknown-value",
                BitbucketCloudWebhookCommitSummaryMarkup.UNRECOGNIZED);
    }
}
