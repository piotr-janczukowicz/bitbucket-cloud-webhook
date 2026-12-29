package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestapproved;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PullrequestApprovedCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestApprovedApprovalIsCopied() {
        final BitbucketCloudWebhookPullrequestApprovedApproval fixture =
                PullrequestApprovedCatalogFixtures.webhookPullrequestApprovedApproval();

        assertThat(BitbucketCloudWebhookPullrequestApprovedApprovalBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestApprovedEventIsCopied() {
        final BitbucketCloudWebhookPullrequestApprovedEvent fixture =
                PullrequestApprovedCatalogFixtures.webhookPullrequestApprovedEvent();

        assertThat(BitbucketCloudWebhookPullrequestApprovedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
