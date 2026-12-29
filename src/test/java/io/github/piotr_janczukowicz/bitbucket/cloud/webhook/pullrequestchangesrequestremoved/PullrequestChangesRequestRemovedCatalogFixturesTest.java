package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestchangesrequestremoved;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PullrequestChangesRequestRemovedCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestChangesRequestRemovedChangesRequestIsCopied() {
        final BitbucketCloudWebhookPullrequestChangesRequestRemovedChangesRequest fixture =
                PullrequestChangesRequestRemovedCatalogFixtures.webhookPullrequestChangesRequestRemovedChangesRequest();

        assertThat(BitbucketCloudWebhookPullrequestChangesRequestRemovedChangesRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestChangesRequestRemovedEventIsCopied() {
        final BitbucketCloudWebhookPullrequestChangesRequestRemovedEvent fixture =
                PullrequestChangesRequestRemovedCatalogFixtures.webhookPullrequestChangesRequestRemovedEvent();

        assertThat(BitbucketCloudWebhookPullrequestChangesRequestRemovedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
