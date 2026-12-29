package io.github.piotr_janczukowicz.bitbucket.cloud.webhook;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.json.BitbucketCloudWebhookJsonMappers;
import io.github.piotr_janczukowicz.json.JsonCodec;
import io.github.piotr_janczukowicz.json.JsonType;

final class TestJsonCodec implements JsonCodec {

    static final JsonCodec INSTANCE = new TestJsonCodec();

    private TestJsonCodec() {}

    @Override
    public <T> T decode(final byte[] json, final Class<T> type) {
        return BitbucketCloudWebhookJsonMappers.defaults().readValue(json, type);
    }

    @Override
    public <T> T decode(final byte[] json, final JsonType<T> type) {
        return BitbucketCloudWebhookJsonMappers.defaults()
                .readValue(json, BitbucketCloudWebhookJsonMappers.defaults().constructType(type.javaType()));
    }

    @Override
    public byte[] encode(final Object value) {
        return BitbucketCloudWebhookJsonMappers.defaults().writeValueAsBytes(value);
    }
}
