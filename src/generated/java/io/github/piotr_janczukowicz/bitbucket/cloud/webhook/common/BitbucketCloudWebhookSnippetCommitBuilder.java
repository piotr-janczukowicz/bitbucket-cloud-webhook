package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketCloudWebhookSnippetCommitBuilder {

    private String type;
    private String hash;
    private Instant date;
    private BitbucketCloudWebhookAuthor author;
    private BitbucketCloudWebhookCommitter committer;
    private String message;
    private BitbucketCloudWebhookSnippetCommitSummary summary;
    private List<BitbucketCloudWebhookBaseCommit> parents;
    private BitbucketCloudWebhookSnippetCommitLinks links;
    private BitbucketCloudWebhookSnippet snippet;
    private Map<String, Object> additionalProperties;

    private BitbucketCloudWebhookSnippetCommitBuilder() {}

    public static BitbucketCloudWebhookSnippetCommitBuilder builder() {
        return new BitbucketCloudWebhookSnippetCommitBuilder();
    }

    public static BitbucketCloudWebhookSnippetCommitBuilder builder(final BitbucketCloudWebhookSnippetCommit from) {
        return new BitbucketCloudWebhookSnippetCommitBuilder()
                .type(from.type())
                .hash(from.hash())
                .date(from.date())
                .author(from.author())
                .committer(from.committer())
                .message(from.message())
                .summary(from.summary())
                .parents(from.parents())
                .links(from.links())
                .snippet(from.snippet())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCloudWebhookSnippetCommitBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookSnippetCommitBuilder hash(final String hash) {
        this.hash = hash;
        return this;
    }

    public BitbucketCloudWebhookSnippetCommitBuilder date(final Instant date) {
        this.date = date;
        return this;
    }

    public BitbucketCloudWebhookSnippetCommitBuilder author(final BitbucketCloudWebhookAuthor author) {
        this.author = author;
        return this;
    }

    public BitbucketCloudWebhookSnippetCommitBuilder committer(final BitbucketCloudWebhookCommitter committer) {
        this.committer = committer;
        return this;
    }

    public BitbucketCloudWebhookSnippetCommitBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public BitbucketCloudWebhookSnippetCommitBuilder summary(final BitbucketCloudWebhookSnippetCommitSummary summary) {
        this.summary = summary;
        return this;
    }

    public BitbucketCloudWebhookSnippetCommitBuilder parents(final List<BitbucketCloudWebhookBaseCommit> parents) {
        this.parents = parents;
        return this;
    }

    public BitbucketCloudWebhookSnippetCommitBuilder links(final BitbucketCloudWebhookSnippetCommitLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCloudWebhookSnippetCommitBuilder snippet(final BitbucketCloudWebhookSnippet snippet) {
        this.snippet = snippet;
        return this;
    }

    public BitbucketCloudWebhookSnippetCommitBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCloudWebhookSnippetCommit build() {
        return new BitbucketCloudWebhookSnippetCommit(type, hash, date, author, committer, message, summary, parents, links, snippet, additionalProperties);
    }
}
