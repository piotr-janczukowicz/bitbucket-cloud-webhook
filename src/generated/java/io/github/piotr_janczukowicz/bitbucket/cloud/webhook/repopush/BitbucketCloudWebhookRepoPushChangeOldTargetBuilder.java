package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAuthor;
import java.time.Instant;
import java.util.List;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeOldTargetBuilder {

    private String type;
    private String hash;
    private BitbucketCloudWebhookAuthor author;
    private String message;
    private Instant date;
    private List<BitbucketCloudWebhookRepoPushChangeOldTargetParent> parents;
    private BitbucketCloudWebhookRepoPushChangeOldTargetLinks links;
    private BitbucketCloudWebhookRepoPushChangeOldTargetSummary summary;

    private BitbucketCloudWebhookRepoPushChangeOldTargetBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeOldTargetBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeOldTargetBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeOldTargetBuilder builder(final BitbucketCloudWebhookRepoPushChangeOldTarget from) {
        return new BitbucketCloudWebhookRepoPushChangeOldTargetBuilder()
                .type(from.type())
                .hash(from.hash())
                .author(from.author())
                .message(from.message())
                .date(from.date())
                .parents(from.parents())
                .links(from.links())
                .summary(from.summary());
    }

    public BitbucketCloudWebhookRepoPushChangeOldTargetBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldTargetBuilder hash(final String hash) {
        this.hash = hash;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldTargetBuilder author(final BitbucketCloudWebhookAuthor author) {
        this.author = author;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldTargetBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldTargetBuilder date(final Instant date) {
        this.date = date;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldTargetBuilder parents(final List<BitbucketCloudWebhookRepoPushChangeOldTargetParent> parents) {
        this.parents = parents;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldTargetBuilder links(final BitbucketCloudWebhookRepoPushChangeOldTargetLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldTargetBuilder summary(final BitbucketCloudWebhookRepoPushChangeOldTargetSummary summary) {
        this.summary = summary;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldTarget build() {
        return new BitbucketCloudWebhookRepoPushChangeOldTarget(type, hash, author, message, date, parents, links, summary);
    }
}
