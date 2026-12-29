package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pipelinespancreated;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PipelineSpanCreatedCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPipelineSpanCreatedEventIsCopied() {
        final BitbucketCloudWebhookPipelineSpanCreatedEvent fixture =
                PipelineSpanCreatedCatalogFixtures.webhookPipelineSpanCreatedEvent();

        assertThat(BitbucketCloudWebhookPipelineSpanCreatedEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPipelineSpanCreatedResourceSpanIsCopied() {
        final BitbucketCloudWebhookPipelineSpanCreatedResourceSpan fixture =
                PipelineSpanCreatedCatalogFixtures.webhookPipelineSpanCreatedResourceSpan();

        assertThat(BitbucketCloudWebhookPipelineSpanCreatedResourceSpanBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPipelineSpanCreatedResourceSpanScopeSpanIsCopied() {
        final BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpan fixture =
                PipelineSpanCreatedCatalogFixtures.webhookPipelineSpanCreatedResourceSpanScopeSpan();

        assertThat(BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanIsCopied() {
        final BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpan fixture =
                PipelineSpanCreatedCatalogFixtures.webhookPipelineSpanCreatedResourceSpanScopeSpanSpan();

        assertThat(BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttributeIsCopied() {
        final BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttribute fixture =
                PipelineSpanCreatedCatalogFixtures.webhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttribute();

        assertThat(BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttributeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttributeValueIsCopied() {
        final BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttributeValue fixture =
                PipelineSpanCreatedCatalogFixtures.webhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttributeValue();

        assertThat(BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanAttributeValueBuilder.builder(
                                fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventIsCopied() {
        final BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEvent fixture =
                PipelineSpanCreatedCatalogFixtures.webhookPipelineSpanCreatedResourceSpanScopeSpanSpanEvent();

        assertThat(BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttributeIsCopied() {
        final BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttribute fixture =
                PipelineSpanCreatedCatalogFixtures.webhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttribute();

        assertThat(BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttributeBuilder.builder(
                                fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttributeValueIsCopied() {
        final BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttributeValue fixture =
                PipelineSpanCreatedCatalogFixtures
                        .webhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttributeValue();

        assertThat(BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanEventAttributeValueBuilder.builder(
                                fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanStatusIsCopied() {
        final BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanStatus fixture =
                PipelineSpanCreatedCatalogFixtures.webhookPipelineSpanCreatedResourceSpanScopeSpanSpanStatus();

        assertThat(BitbucketCloudWebhookPipelineSpanCreatedResourceSpanScopeSpanSpanStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
