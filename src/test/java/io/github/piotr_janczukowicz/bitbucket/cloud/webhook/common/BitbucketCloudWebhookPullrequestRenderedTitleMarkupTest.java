package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketCloudWebhookPullrequestRenderedTitleMarkupTest
        extends AbstractOpenStringEnumTest<BitbucketCloudWebhookPullrequestRenderedTitleMarkup> {

    BitbucketCloudWebhookPullrequestRenderedTitleMarkupTest() {
        super(
                BitbucketCloudWebhookPullrequestRenderedTitleMarkup.class,
                BitbucketCloudWebhookPullrequestRenderedTitleMarkup::of,
                BitbucketCloudWebhookPullrequestRenderedTitleMarkup::value,
                "unknown-value",
                BitbucketCloudWebhookPullrequestRenderedTitleMarkup.UNRECOGNIZED);
    }
}
