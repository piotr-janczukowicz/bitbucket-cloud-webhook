package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAuthor;
import java.time.Instant;
import java.util.List;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeNewTargetBuilder {

    private String type;
    private String hash;
    private BitbucketCloudWebhookAuthor author;
    private String message;
    private Instant date;
    private List<BitbucketCloudWebhookRepoPushChangeNewTargetParent> parents;
    private BitbucketCloudWebhookRepoPushChangeNewTargetLinks links;
    private BitbucketCloudWebhookRepoPushChangeNewTargetSummary summary;

    private BitbucketCloudWebhookRepoPushChangeNewTargetBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeNewTargetBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeNewTargetBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeNewTargetBuilder builder(final BitbucketCloudWebhookRepoPushChangeNewTarget from) {
        return new BitbucketCloudWebhookRepoPushChangeNewTargetBuilder()
                .type(from.type())
                .hash(from.hash())
                .author(from.author())
                .message(from.message())
                .date(from.date())
                .parents(from.parents())
                .links(from.links())
                .summary(from.summary());
    }

    public BitbucketCloudWebhookRepoPushChangeNewTargetBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewTargetBuilder hash(final String hash) {
        this.hash = hash;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewTargetBuilder author(final BitbucketCloudWebhookAuthor author) {
        this.author = author;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewTargetBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewTargetBuilder date(final Instant date) {
        this.date = date;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewTargetBuilder parents(final List<BitbucketCloudWebhookRepoPushChangeNewTargetParent> parents) {
        this.parents = parents;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewTargetBuilder links(final BitbucketCloudWebhookRepoPushChangeNewTargetLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewTargetBuilder summary(final BitbucketCloudWebhookRepoPushChangeNewTargetSummary summary) {
        this.summary = summary;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewTarget build() {
        return new BitbucketCloudWebhookRepoPushChangeNewTarget(type, hash, author, message, date, parents, links, summary);
    }
}
