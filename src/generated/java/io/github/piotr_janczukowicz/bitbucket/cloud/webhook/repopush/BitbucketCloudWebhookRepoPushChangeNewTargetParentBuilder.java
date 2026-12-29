package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeNewTargetParentBuilder {

    private String type;
    private String hash;
    private BitbucketCloudWebhookRepoPushChangeNewTargetParentLinks links;

    private BitbucketCloudWebhookRepoPushChangeNewTargetParentBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeNewTargetParentBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeNewTargetParentBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeNewTargetParentBuilder builder(final BitbucketCloudWebhookRepoPushChangeNewTargetParent from) {
        return new BitbucketCloudWebhookRepoPushChangeNewTargetParentBuilder()
                .type(from.type())
                .hash(from.hash())
                .links(from.links());
    }

    public BitbucketCloudWebhookRepoPushChangeNewTargetParentBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewTargetParentBuilder hash(final String hash) {
        this.hash = hash;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewTargetParentBuilder links(final BitbucketCloudWebhookRepoPushChangeNewTargetParentLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewTargetParent build() {
        return new BitbucketCloudWebhookRepoPushChangeNewTargetParent(type, hash, links);
    }
}
