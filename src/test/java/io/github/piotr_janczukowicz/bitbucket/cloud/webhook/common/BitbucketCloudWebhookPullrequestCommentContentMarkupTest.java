package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketCloudWebhookPullrequestCommentContentMarkupTest
        extends AbstractOpenStringEnumTest<BitbucketCloudWebhookPullrequestCommentContentMarkup> {

    BitbucketCloudWebhookPullrequestCommentContentMarkupTest() {
        super(
                BitbucketCloudWebhookPullrequestCommentContentMarkup.class,
                BitbucketCloudWebhookPullrequestCommentContentMarkup::of,
                BitbucketCloudWebhookPullrequestCommentContentMarkup::value,
                "unknown-value",
                BitbucketCloudWebhookPullrequestCommentContentMarkup.UNRECOGNIZED);
    }
}
