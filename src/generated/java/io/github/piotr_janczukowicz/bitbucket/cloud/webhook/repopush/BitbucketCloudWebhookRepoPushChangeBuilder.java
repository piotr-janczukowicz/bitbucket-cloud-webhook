package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketCloudWebhookRepoPushChangeBuilder {

    private BitbucketCloudWebhookRepoPushChangeNew newValue;
    private BitbucketCloudWebhookRepoPushChangeOld old;
    private BitbucketCloudWebhookRepoPushChangeLinks links;
    private Boolean created;
    private Boolean forced;
    private Boolean closed;
    private List<BitbucketCloudWebhookRepoPushChangeCommit> commits;
    private Boolean truncated;

    private BitbucketCloudWebhookRepoPushChangeBuilder() {}

    public static BitbucketCloudWebhookRepoPushChangeBuilder builder() {
        return new BitbucketCloudWebhookRepoPushChangeBuilder();
    }

    public static BitbucketCloudWebhookRepoPushChangeBuilder builder(final BitbucketCloudWebhookRepoPushChange from) {
        return new BitbucketCloudWebhookRepoPushChangeBuilder()
                .newValue(from.newValue())
                .old(from.old())
                .links(from.links())
                .created(from.created())
                .forced(from.forced())
                .closed(from.closed())
                .commits(from.commits())
                .truncated(from.truncated());
    }

    public BitbucketCloudWebhookRepoPushChangeBuilder newValue(final BitbucketCloudWebhookRepoPushChangeNew newValue) {
        this.newValue = newValue;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeBuilder old(final BitbucketCloudWebhookRepoPushChangeOld old) {
        this.old = old;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeBuilder links(final BitbucketCloudWebhookRepoPushChangeLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeBuilder created(final Boolean created) {
        this.created = created;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeBuilder forced(final Boolean forced) {
        this.forced = forced;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeBuilder closed(final Boolean closed) {
        this.closed = closed;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeBuilder commits(final List<BitbucketCloudWebhookRepoPushChangeCommit> commits) {
        this.commits = commits;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChangeBuilder truncated(final Boolean truncated) {
        this.truncated = truncated;
        return this;
    }

    public BitbucketCloudWebhookRepoPushChange build() {
        return new BitbucketCloudWebhookRepoPushChange(newValue, old, links, created, forced, closed, commits, truncated);
    }
}
