package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestchangesrequestcreated;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PullrequestChangesRequestCreatedCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestChangesRequestCreatedChangesRequestIsCopied() {
        final BitbucketCloudWebhookPullrequestChangesRequestCreatedChangesRequest fixture =
                PullrequestChangesRequestCreatedCatalogFixtures.webhookPullrequestChangesRequestCreatedChangesRequest();

        assertThat(BitbucketCloudWebhookPullrequestChangesRequestCreatedChangesRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPullrequestChangesRequestCreatedEventIsCopied() {
        final BitbucketCloudWebhookPullrequestChangesRequestCreatedEvent fixture =
                PullrequestChangesRequestCreatedCatalogFixtures.webhookPullrequestChangesRequestCreatedEvent();

        assertThat(BitbucketCloudWebhookPullrequestChangesRequestCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
