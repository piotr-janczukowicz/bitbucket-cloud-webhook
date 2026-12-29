package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.BaseMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class BitbucketCloudWebhookCommentMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final BitbucketCloudWebhookComment decoded =
                decode("webhook-comment-unknown.json", BitbucketCloudWebhookComment.class);

        assertThat(decoded).isInstanceOf(BitbucketCloudWebhookCommentUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("webhook-comment-unknown.json", BitbucketCloudWebhookComment.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText("{\"items\":[" + tree("webhook-comment-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(BitbucketCloudWebhookCommentUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("webhook-comment-unknown.json"));
    }

    private record ListOf(List<BitbucketCloudWebhookComment> items) {}
}
