package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeOldTargetParentBuilder {

    private String type;
    private String hash;
    private BitbucketCloudWebhookRepoPushChangeOldTargetParentLinks links;

    private BitbucketCloudWebhookRepoPushChangeOldTargetParentBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeOldTargetParentBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeOldTargetParentBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeOldTargetParentBuilder builder(final BitbucketCloudWebhookRepoPushChangeOldTargetParent from) {
        return new BitbucketCloudWebhookRepoPushChangeOldTargetParentBuilder()
                .type(from.type())
                .hash(from.hash())
                .links(from.links());
    }

    public BitbucketCloudWebhookRepoPushChangeOldTargetParentBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldTargetParentBuilder hash(final String hash) {
        this.hash = hash;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldTargetParentBuilder links(final BitbucketCloudWebhookRepoPushChangeOldTargetParentLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldTargetParent build() {
        return new BitbucketCloudWebhookRepoPushChangeOldTargetParent(type, hash, links);
    }
}
