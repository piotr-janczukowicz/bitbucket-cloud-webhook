package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookAuthor;
import java.time.Instant;
import java.util.List;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeCommitBuilder {

    private String hash;
    private String type;
    private String message;
    private BitbucketCloudWebhookAuthor author;
    private BitbucketCloudWebhookRepoPushChangeCommitLinks links;
    private Instant date;
    private BitbucketCloudWebhookRepoPushChangeCommitSummary summary;
    private List<BitbucketCloudWebhookRepoPushChangeCommitParent> parents;

    private BitbucketCloudWebhookRepoPushChangeCommitBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeCommitBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeCommitBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeCommitBuilder builder(final BitbucketCloudWebhookRepoPushChangeCommit from) {
        return new BitbucketCloudWebhookRepoPushChangeCommitBuilder()
                .hash(from.hash())
                .type(from.type())
                .message(from.message())
                .author(from.author())
                .links(from.links())
                .date(from.date())
                .summary(from.summary())
                .parents(from.parents());
    }

    public BitbucketCloudWebhookRepoPushChangeCommitBuilder hash(final String hash) {
        this.hash = hash;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeCommitBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeCommitBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeCommitBuilder author(final BitbucketCloudWebhookAuthor author) {
        this.author = author;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeCommitBuilder links(final BitbucketCloudWebhookRepoPushChangeCommitLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeCommitBuilder date(final Instant date) {
        this.date = date;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeCommitBuilder summary(final BitbucketCloudWebhookRepoPushChangeCommitSummary summary) {
        this.summary = summary;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeCommitBuilder parents(final List<BitbucketCloudWebhookRepoPushChangeCommitParent> parents) {
        this.parents = parents;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeCommit build() {
        return new BitbucketCloudWebhookRepoPushChangeCommit(hash, type, message, author, links, date, summary, parents);
    }
}
