package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketCloudWebhookBranchBuilder {

    private String type;
    private BitbucketCloudWebhookBranchLinks links;
    private String name;
    private BitbucketCloudWebhookCommit target;
    private List<BitbucketCloudWebhookBranchMergeStrategy> mergeStrategies;
    private String defaultMergeStrategy;
    private Map<String, Object> additionalProperties;

    private BitbucketCloudWebhookBranchBuilder() {}

    public static BitbucketCloudWebhookBranchBuilder builder() {
        return new BitbucketCloudWebhookBranchBuilder();
    }

    public static BitbucketCloudWebhookBranchBuilder builder(final BitbucketCloudWebhookBranch from) {
        return new BitbucketCloudWebhookBranchBuilder()
                .type(from.type())
                .links(from.links())
                .name(from.name())
                .target(from.target())
                .mergeStrategies(from.mergeStrategies())
                .defaultMergeStrategy(from.defaultMergeStrategy())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCloudWebhookBranchBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookBranchBuilder links(final BitbucketCloudWebhookBranchLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCloudWebhookBranchBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookBranchBuilder target(final BitbucketCloudWebhookCommit target) {
        this.target = target;
        return this;
    }

    public BitbucketCloudWebhookBranchBuilder mergeStrategies(final List<BitbucketCloudWebhookBranchMergeStrategy> mergeStrategies) {
        this.mergeStrategies = mergeStrategies;
        return this;
    }

    public BitbucketCloudWebhookBranchBuilder defaultMergeStrategy(final String defaultMergeStrategy) {
        this.defaultMergeStrategy = defaultMergeStrategy;
        return this;
    }

    public BitbucketCloudWebhookBranchBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCloudWebhookBranch build() {
        return new BitbucketCloudWebhookBranch(type, links, name, target, mergeStrategies, defaultMergeStrategy, additionalProperties);
    }
}
