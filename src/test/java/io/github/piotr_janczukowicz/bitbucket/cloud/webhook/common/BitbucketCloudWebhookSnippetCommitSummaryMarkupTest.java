package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketCloudWebhookSnippetCommitSummaryMarkupTest
        extends AbstractOpenStringEnumTest<BitbucketCloudWebhookSnippetCommitSummaryMarkup> {

    BitbucketCloudWebhookSnippetCommitSummaryMarkupTest() {
        super(
                BitbucketCloudWebhookSnippetCommitSummaryMarkup.class,
                BitbucketCloudWebhookSnippetCommitSummaryMarkup::of,
                BitbucketCloudWebhookSnippetCommitSummaryMarkup::value,
                "unknown-value",
                BitbucketCloudWebhookSnippetCommitSummaryMarkup.UNRECOGNIZED);
    }
}
