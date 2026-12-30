package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketCloudWebhookPullrequestEndpointBranchBuilder {

    private String name;
    private List<BitbucketCloudWebhookPullrequestEndpointBranchMergeStrategy> mergeStrategies;
    private String defaultMergeStrategy;
    private List<String> syncStrategies;

    private BitbucketCloudWebhookPullrequestEndpointBranchBuilder() {}

    public static BitbucketCloudWebhookPullrequestEndpointBranchBuilder builder() {
        return new BitbucketCloudWebhookPullrequestEndpointBranchBuilder();
    }

    public static BitbucketCloudWebhookPullrequestEndpointBranchBuilder builder(final BitbucketCloudWebhookPullrequestEndpointBranch from) {
        return new BitbucketCloudWebhookPullrequestEndpointBranchBuilder()
                .name(from.name())
                .mergeStrategies(from.mergeStrategies())
                .defaultMergeStrategy(from.defaultMergeStrategy())
                .syncStrategies(from.syncStrategies());
    }

    public BitbucketCloudWebhookPullrequestEndpointBranchBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookPullrequestEndpointBranchBuilder mergeStrategies(final List<BitbucketCloudWebhookPullrequestEndpointBranchMergeStrategy> mergeStrategies) {
        this.mergeStrategies = mergeStrategies;
        return this;
    }

    public BitbucketCloudWebhookPullrequestEndpointBranchBuilder defaultMergeStrategy(final String defaultMergeStrategy) {
        this.defaultMergeStrategy = defaultMergeStrategy;
        return this;
    }

    public BitbucketCloudWebhookPullrequestEndpointBranchBuilder syncStrategies(final List<String> syncStrategies) {
        this.syncStrategies = syncStrategies;
        return this;
    }

    public BitbucketCloudWebhookPullrequestEndpointBranch build() {
        return new BitbucketCloudWebhookPullrequestEndpointBranch(name, mergeStrategies, defaultMergeStrategy, syncStrategies);
    }
}
