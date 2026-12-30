package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketCloudWebhookParticipantRoleTest
        extends AbstractOpenStringEnumTest<BitbucketCloudWebhookParticipantRole> {

    BitbucketCloudWebhookParticipantRoleTest() {
        super(
                BitbucketCloudWebhookParticipantRole.class,
                BitbucketCloudWebhookParticipantRole::of,
                BitbucketCloudWebhookParticipantRole::value,
                "unknown-value",
                BitbucketCloudWebhookParticipantRole.UNRECOGNIZED);
    }
}
