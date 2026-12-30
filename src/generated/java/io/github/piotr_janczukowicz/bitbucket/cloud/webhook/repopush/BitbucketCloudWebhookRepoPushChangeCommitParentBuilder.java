package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeCommitParentBuilder {

    private String type;
    private String hash;
    private BitbucketCloudWebhookRepoPushChangeCommitParentLinks links;

    private BitbucketCloudWebhookRepoPushChangeCommitParentBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeCommitParentBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeCommitParentBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeCommitParentBuilder builder(final BitbucketCloudWebhookRepoPushChangeCommitParent from) {
        return new BitbucketCloudWebhookRepoPushChangeCommitParentBuilder()
                .type(from.type())
                .hash(from.hash())
                .links(from.links());
    }

    public BitbucketCloudWebhookRepoPushChangeCommitParentBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeCommitParentBuilder hash(final String hash) {
        this.hash = hash;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeCommitParentBuilder links(final BitbucketCloudWebhookRepoPushChangeCommitParentLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeCommitParent build() {
        return new BitbucketCloudWebhookRepoPushChangeCommitParent(type, hash, links);
    }
}
