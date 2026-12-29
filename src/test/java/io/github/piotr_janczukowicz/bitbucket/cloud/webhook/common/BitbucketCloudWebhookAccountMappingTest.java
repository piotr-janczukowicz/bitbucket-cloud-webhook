package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.BaseMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class BitbucketCloudWebhookAccountMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final BitbucketCloudWebhookAccount decoded =
                decode("webhook-account-unknown.json", BitbucketCloudWebhookAccount.class);

        assertThat(decoded).isInstanceOf(BitbucketCloudWebhookAccountUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("webhook-account-unknown.json", BitbucketCloudWebhookAccount.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText("{\"items\":[" + tree("webhook-account-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(BitbucketCloudWebhookAccountUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("webhook-account-unknown.json"));
    }

    private record ListOf(List<BitbucketCloudWebhookAccount> items) {}
}
