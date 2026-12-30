package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookCommitstatusLinksBuilder {

    private BitbucketCloudWebhookCommitstatusLinksSelf self;
    private BitbucketCloudWebhookCommitstatusLinksCommit commit;

    private BitbucketCloudWebhookCommitstatusLinksBuilder() {}

    public static BitbucketCloudWebhookCommitstatusLinksBuilder builder() {
        return new BitbucketCloudWebhookCommitstatusLinksBuilder();
    }

    public static BitbucketCloudWebhookCommitstatusLinksBuilder builder(final BitbucketCloudWebhookCommitstatusLinks from) {
        return new BitbucketCloudWebhookCommitstatusLinksBuilder()
                .self(from.self())
                .commit(from.commit());
    }

    public BitbucketCloudWebhookCommitstatusLinksBuilder self(final BitbucketCloudWebhookCommitstatusLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketCloudWebhookCommitstatusLinksBuilder commit(final BitbucketCloudWebhookCommitstatusLinksCommit commit) {
        this.commit = commit;
        return this;
    }

    public BitbucketCloudWebhookCommitstatusLinks build() {
        return new BitbucketCloudWebhookCommitstatusLinks(self, commit);
    }
}
