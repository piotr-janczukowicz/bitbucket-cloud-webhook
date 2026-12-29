package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketCloudWebhookIssueCommentContentMarkupTest
        extends AbstractOpenStringEnumTest<BitbucketCloudWebhookIssueCommentContentMarkup> {

    BitbucketCloudWebhookIssueCommentContentMarkupTest() {
        super(
                BitbucketCloudWebhookIssueCommentContentMarkup.class,
                BitbucketCloudWebhookIssueCommentContentMarkup::of,
                BitbucketCloudWebhookIssueCommentContentMarkup::value,
                "unknown-value",
                BitbucketCloudWebhookIssueCommentContentMarkup.UNRECOGNIZED);
    }
}
