package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketCloudWebhookCommitBuilder {

    private String type;
    private String hash;
    private Instant date;
    private BitbucketCloudWebhookAuthor author;
    private BitbucketCloudWebhookCommitter committer;
    private String message;
    private BitbucketCloudWebhookCommitSummary summary;
    private List<BitbucketCloudWebhookBaseCommit> parents;
    private BitbucketCloudWebhookRepository repository;
    private List<BitbucketCloudWebhookParticipant> participants;
    private Map<String, Object> additionalProperties;

    private BitbucketCloudWebhookCommitBuilder() {}

    public static BitbucketCloudWebhookCommitBuilder builder() {
        return new BitbucketCloudWebhookCommitBuilder();
    }

    public static BitbucketCloudWebhookCommitBuilder builder(final BitbucketCloudWebhookCommit from) {
        return new BitbucketCloudWebhookCommitBuilder()
                .type(from.type())
                .hash(from.hash())
                .date(from.date())
                .author(from.author())
                .committer(from.committer())
                .message(from.message())
                .summary(from.summary())
                .parents(from.parents())
                .repository(from.repository())
                .participants(from.participants())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCloudWebhookCommitBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookCommitBuilder hash(final String hash) {
        this.hash = hash;
        return this;
    }

    public BitbucketCloudWebhookCommitBuilder date(final Instant date) {
        this.date = date;
        return this;
    }

    public BitbucketCloudWebhookCommitBuilder author(final BitbucketCloudWebhookAuthor author) {
        this.author = author;
        return this;
    }

    public BitbucketCloudWebhookCommitBuilder committer(final BitbucketCloudWebhookCommitter committer) {
        this.committer = committer;
        return this;
    }

    public BitbucketCloudWebhookCommitBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public BitbucketCloudWebhookCommitBuilder summary(final BitbucketCloudWebhookCommitSummary summary) {
        this.summary = summary;
        return this;
    }

    public BitbucketCloudWebhookCommitBuilder parents(final List<BitbucketCloudWebhookBaseCommit> parents) {
        this.parents = parents;
        return this;
    }

    public BitbucketCloudWebhookCommitBuilder repository(final BitbucketCloudWebhookRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketCloudWebhookCommitBuilder participants(final List<BitbucketCloudWebhookParticipant> participants) {
        this.participants = participants;
        return this;
    }

    public BitbucketCloudWebhookCommitBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCloudWebhookCommit build() {
        return new BitbucketCloudWebhookCommit(type, hash, date, author, committer, message, summary, parents, repository, participants, additionalProperties);
    }
}
