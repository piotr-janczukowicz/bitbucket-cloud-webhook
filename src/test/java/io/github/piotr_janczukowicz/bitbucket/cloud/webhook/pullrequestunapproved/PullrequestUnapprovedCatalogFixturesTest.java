package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestunapproved;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PullrequestUnapprovedCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestUnapprovedApprovalIsCopied() {
        final BitbucketCloudWebhookPullrequestUnapprovedApproval fixture =
                PullrequestUnapprovedCatalogFixtures.webhookPullrequestUnapprovedApproval();

        assertThat(BitbucketCloudWebhookPullrequestUnapprovedApprovalBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestUnapprovedEventIsCopied() {
        final BitbucketCloudWebhookPullrequestUnapprovedEvent fixture =
                PullrequestUnapprovedCatalogFixtures.webhookPullrequestUnapprovedEvent();

        assertThat(BitbucketCloudWebhookPullrequestUnapprovedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
