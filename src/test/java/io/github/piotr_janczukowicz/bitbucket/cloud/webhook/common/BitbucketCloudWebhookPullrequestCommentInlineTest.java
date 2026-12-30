package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketCloudWebhookPullrequestCommentInlineTest {

    @Test
    void constructor_shouldRefuseNull_whenPathIsNull() {
        final BitbucketCloudWebhookPullrequestCommentInlineBuilder builder =
                BitbucketCloudWebhookPullrequestCommentInlineBuilder.builder(
                                CommonCatalogFixtures.webhookPullrequestCommentInline())
                        .path(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("path");
    }
}
