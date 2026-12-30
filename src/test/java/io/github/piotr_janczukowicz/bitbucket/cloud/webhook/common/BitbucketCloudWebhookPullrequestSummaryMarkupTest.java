package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketCloudWebhookPullrequestSummaryMarkupTest
        extends AbstractOpenStringEnumTest<BitbucketCloudWebhookPullrequestSummaryMarkup> {

    BitbucketCloudWebhookPullrequestSummaryMarkupTest() {
        super(
                BitbucketCloudWebhookPullrequestSummaryMarkup.class,
                BitbucketCloudWebhookPullrequestSummaryMarkup::of,
                BitbucketCloudWebhookPullrequestSummaryMarkup::value,
                "unknown-value",
                BitbucketCloudWebhookPullrequestSummaryMarkup.UNRECOGNIZED);
    }
}
