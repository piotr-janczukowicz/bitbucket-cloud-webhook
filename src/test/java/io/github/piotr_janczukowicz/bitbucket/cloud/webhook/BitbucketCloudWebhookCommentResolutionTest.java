package io.github.piotr_janczukowicz.bitbucket.cloud.webhook;

import static org.assertj.core.api.InstanceOfAssertFactories.type;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcommentresolved.BitbucketCloudWebhookPullrequestCommentResolvedEvent;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketCloudWebhookCommentResolutionTest {

    private final BitbucketCloudWebhookDecoder decoder = BitbucketCloudWebhookDecoder.create();

    @Test
    void decodeDelivery_shouldReadAResolutionWithoutValues_whenTheResolvedCommentCarriesAnEmptyObject() {
        final byte[] body = """
            {"comment": {"type": "pullrequest_comment", "id": 1, "resolution": {}}}
            """.getBytes(StandardCharsets.UTF_8);

        final BitbucketCloudWebhookDelivery delivery = decoder.decodeDelivery("pullrequest:comment_resolved", body);

        assertSoftly(softly -> {
            softly.assertThat(delivery.fallbackReason()).isNull();
            softly.assertThat(delivery.event())
                    .asInstanceOf(type(BitbucketCloudWebhookPullrequestCommentResolvedEvent.class))
                    .extracting(event -> event.comment().resolution())
                    .isNotNull()
                    .hasAllNullFieldsOrPropertiesExcept("additionalProperties");
        });
    }
}
