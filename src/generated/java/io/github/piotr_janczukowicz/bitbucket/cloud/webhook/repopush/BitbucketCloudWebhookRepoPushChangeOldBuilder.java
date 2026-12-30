package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeOldBuilder {

    private String type;
    private String name;
    private BitbucketCloudWebhookRepoPushChangeOldTarget target;
    private BitbucketCloudWebhookRepoPushChangeOldLinks links;
    private List<String> mergeStrategies;
    private List<String> syncStrategies;
    private String defaultMergeStrategy;

    private BitbucketCloudWebhookRepoPushChangeOldBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeOldBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeOldBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeOldBuilder builder(final BitbucketCloudWebhookRepoPushChangeOld from) {
        return new BitbucketCloudWebhookRepoPushChangeOldBuilder()
                .type(from.type())
                .name(from.name())
                .target(from.target())
                .links(from.links())
                .mergeStrategies(from.mergeStrategies())
                .syncStrategies(from.syncStrategies())
                .defaultMergeStrategy(from.defaultMergeStrategy());
    }

    public BitbucketCloudWebhookRepoPushChangeOldBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldBuilder target(final BitbucketCloudWebhookRepoPushChangeOldTarget target) {
        this.target = target;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldBuilder links(final BitbucketCloudWebhookRepoPushChangeOldLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldBuilder mergeStrategies(final List<String> mergeStrategies) {
        this.mergeStrategies = mergeStrategies;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldBuilder syncStrategies(final List<String> syncStrategies) {
        this.syncStrategies = syncStrategies;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOldBuilder defaultMergeStrategy(final String defaultMergeStrategy) {
        this.defaultMergeStrategy = defaultMergeStrategy;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeOld build() {
        return new BitbucketCloudWebhookRepoPushChangeOld(type, name, target, links, mergeStrategies, syncStrategies, defaultMergeStrategy);
    }
}
