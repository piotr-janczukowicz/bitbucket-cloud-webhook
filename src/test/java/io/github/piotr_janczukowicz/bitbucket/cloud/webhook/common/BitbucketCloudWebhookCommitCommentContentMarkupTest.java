package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketCloudWebhookCommitCommentContentMarkupTest
        extends AbstractOpenStringEnumTest<BitbucketCloudWebhookCommitCommentContentMarkup> {

    BitbucketCloudWebhookCommitCommentContentMarkupTest() {
        super(
                BitbucketCloudWebhookCommitCommentContentMarkup.class,
                BitbucketCloudWebhookCommitCommentContentMarkup::of,
                BitbucketCloudWebhookCommitCommentContentMarkup::value,
                "unknown-value",
                BitbucketCloudWebhookCommitCommentContentMarkup.UNRECOGNIZED);
    }
}
