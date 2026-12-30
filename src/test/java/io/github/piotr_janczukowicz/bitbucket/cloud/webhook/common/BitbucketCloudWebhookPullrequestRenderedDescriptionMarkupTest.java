package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketCloudWebhookPullrequestRenderedDescriptionMarkupTest
        extends AbstractOpenStringEnumTest<BitbucketCloudWebhookPullrequestRenderedDescriptionMarkup> {

    BitbucketCloudWebhookPullrequestRenderedDescriptionMarkupTest() {
        super(
                BitbucketCloudWebhookPullrequestRenderedDescriptionMarkup.class,
                BitbucketCloudWebhookPullrequestRenderedDescriptionMarkup::of,
                BitbucketCloudWebhookPullrequestRenderedDescriptionMarkup::value,
                "unknown-value",
                BitbucketCloudWebhookPullrequestRenderedDescriptionMarkup.UNRECOGNIZED);
    }
}
