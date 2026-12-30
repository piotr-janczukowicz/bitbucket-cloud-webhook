package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketCloudWebhookRepoPushBuilder {

    private List<BitbucketCloudWebhookRepoPushChange> changes;

    private BitbucketCloudWebhookRepoPushBuilder() {}

    public static BitbucketCloudWebhookRepoPushBuilder builder() {
        return new BitbucketCloudWebhookRepoPushBuilder();
    }

    public static BitbucketCloudWebhookRepoPushBuilder builder(final BitbucketCloudWebhookRepoPush from) {
        return new BitbucketCloudWebhookRepoPushBuilder()
                .changes(from.changes());
    }

    public BitbucketCloudWebhookRepoPushBuilder changes(final List<BitbucketCloudWebhookRepoPushChange> changes) {
        this.changes = changes;
        return this;
    }

    public BitbucketCloudWebhookRepoPush build() {
        return new BitbucketCloudWebhookRepoPush(changes);
    }
}
