package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.BaseMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class BitbucketCloudWebhookBaseCommitMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final BitbucketCloudWebhookBaseCommit decoded =
                decode("webhook-base-commit-unknown.json", BitbucketCloudWebhookBaseCommit.class);

        assertThat(decoded).isInstanceOf(BitbucketCloudWebhookBaseCommitUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("webhook-base-commit-unknown.json", BitbucketCloudWebhookBaseCommit.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("webhook-base-commit-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(BitbucketCloudWebhookBaseCommitUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("webhook-base-commit-unknown.json"));
    }

    private record ListOf(List<BitbucketCloudWebhookBaseCommit> items) {}
}
