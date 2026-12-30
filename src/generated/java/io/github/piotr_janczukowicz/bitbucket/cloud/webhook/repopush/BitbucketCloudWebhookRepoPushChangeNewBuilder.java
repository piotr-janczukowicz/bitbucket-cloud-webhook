package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeNewBuilder {

    private String type;
    private String name;
    private BitbucketCloudWebhookRepoPushChangeNewTarget target;
    private BitbucketCloudWebhookRepoPushChangeNewLinks links;
    private List<String> mergeStrategies;
    private List<String> syncStrategies;
    private String defaultMergeStrategy;

    private BitbucketCloudWebhookRepoPushChangeNewBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeNewBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeNewBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeNewBuilder builder(final BitbucketCloudWebhookRepoPushChangeNew from) {
        return new BitbucketCloudWebhookRepoPushChangeNewBuilder()
                .type(from.type())
                .name(from.name())
                .target(from.target())
                .links(from.links())
                .mergeStrategies(from.mergeStrategies())
                .syncStrategies(from.syncStrategies())
                .defaultMergeStrategy(from.defaultMergeStrategy());
    }

    public BitbucketCloudWebhookRepoPushChangeNewBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewBuilder target(final BitbucketCloudWebhookRepoPushChangeNewTarget target) {
        this.target = target;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewBuilder links(final BitbucketCloudWebhookRepoPushChangeNewLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewBuilder mergeStrategies(final List<String> mergeStrategies) {
        this.mergeStrategies = mergeStrategies;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewBuilder syncStrategies(final List<String> syncStrategies) {
        this.syncStrategies = syncStrategies;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNewBuilder defaultMergeStrategy(final String defaultMergeStrategy) {
        this.defaultMergeStrategy = defaultMergeStrategy;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeNew build() {
        return new BitbucketCloudWebhookRepoPushChangeNew(type, name, target, links, mergeStrategies, syncStrategies, defaultMergeStrategy);
    }
}
