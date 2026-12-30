package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketCloudWebhookRepositoryLinksBuilder {

    private BitbucketCloudWebhookRepositoryLinksSelf self;
    private BitbucketCloudWebhookRepositoryLinksHtml html;
    private BitbucketCloudWebhookRepositoryLinksAvatar avatar;
    private BitbucketCloudWebhookRepositoryLinksPullrequests pullrequests;
    private BitbucketCloudWebhookRepositoryLinksCommits commits;
    private BitbucketCloudWebhookRepositoryLinksForks forks;
    private BitbucketCloudWebhookRepositoryLinksWatchers watchers;
    private BitbucketCloudWebhookRepositoryLinksDownloads downloads;
    private List<BitbucketCloudWebhookRepositoryLinksClone> cloneValue;
    private BitbucketCloudWebhookRepositoryLinksHooks hooks;
    private BitbucketCloudWebhookRepositoryLinksBranches branches;
    private BitbucketCloudWebhookRepositoryLinksSource source;
    private BitbucketCloudWebhookRepositoryLinksTags tags;

    private BitbucketCloudWebhookRepositoryLinksBuilder() {}

    public static BitbucketCloudWebhookRepositoryLinksBuilder builder() {
        return new BitbucketCloudWebhookRepositoryLinksBuilder();
    }

    public static BitbucketCloudWebhookRepositoryLinksBuilder builder(final BitbucketCloudWebhookRepositoryLinks from) {
        return new BitbucketCloudWebhookRepositoryLinksBuilder()
                .self(from.self())
                .html(from.html())
                .avatar(from.avatar())
                .pullrequests(from.pullrequests())
                .commits(from.commits())
                .forks(from.forks())
                .watchers(from.watchers())
                .downloads(from.downloads())
                .cloneValue(from.cloneValue())
                .hooks(from.hooks())
                .branches(from.branches())
                .source(from.source())
                .tags(from.tags());
    }

    public BitbucketCloudWebhookRepositoryLinksBuilder self(final BitbucketCloudWebhookRepositoryLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksBuilder html(final BitbucketCloudWebhookRepositoryLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksBuilder avatar(final BitbucketCloudWebhookRepositoryLinksAvatar avatar) {
        this.avatar = avatar;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksBuilder pullrequests(final BitbucketCloudWebhookRepositoryLinksPullrequests pullrequests) {
        this.pullrequests = pullrequests;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksBuilder commits(final BitbucketCloudWebhookRepositoryLinksCommits commits) {
        this.commits = commits;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksBuilder forks(final BitbucketCloudWebhookRepositoryLinksForks forks) {
        this.forks = forks;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksBuilder watchers(final BitbucketCloudWebhookRepositoryLinksWatchers watchers) {
        this.watchers = watchers;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksBuilder downloads(final BitbucketCloudWebhookRepositoryLinksDownloads downloads) {
        this.downloads = downloads;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksBuilder cloneValue(final List<BitbucketCloudWebhookRepositoryLinksClone> cloneValue) {
        this.cloneValue = cloneValue;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksBuilder hooks(final BitbucketCloudWebhookRepositoryLinksHooks hooks) {
        this.hooks = hooks;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksBuilder branches(final BitbucketCloudWebhookRepositoryLinksBranches branches) {
        this.branches = branches;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksBuilder source(final BitbucketCloudWebhookRepositoryLinksSource source) {
        this.source = source;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinksBuilder tags(final BitbucketCloudWebhookRepositoryLinksTags tags) {
        this.tags = tags;
        return this;
    }

    public BitbucketCloudWebhookRepositoryLinks build() {
        return new BitbucketCloudWebhookRepositoryLinks(self, html, avatar, pullrequests, commits, forks, watchers, downloads, cloneValue, hooks, branches, source, tags);
    }
}
