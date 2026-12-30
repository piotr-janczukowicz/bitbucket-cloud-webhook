package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketCloudWebhookPullrequestRenderedReasonMarkupTest
        extends AbstractOpenStringEnumTest<BitbucketCloudWebhookPullrequestRenderedReasonMarkup> {

    BitbucketCloudWebhookPullrequestRenderedReasonMarkupTest() {
        super(
                BitbucketCloudWebhookPullrequestRenderedReasonMarkup.class,
                BitbucketCloudWebhookPullrequestRenderedReasonMarkup::of,
                BitbucketCloudWebhookPullrequestRenderedReasonMarkup::value,
                "unknown-value",
                BitbucketCloudWebhookPullrequestRenderedReasonMarkup.UNRECOGNIZED);
    }
}
