package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketCloudWebhookParticipantStateTest
        extends AbstractOpenStringEnumTest<BitbucketCloudWebhookParticipantState> {

    BitbucketCloudWebhookParticipantStateTest() {
        super(
                BitbucketCloudWebhookParticipantState.class,
                BitbucketCloudWebhookParticipantState::of,
                BitbucketCloudWebhookParticipantState::value,
                "unknown-value",
                BitbucketCloudWebhookParticipantState.UNRECOGNIZED);
    }
}
