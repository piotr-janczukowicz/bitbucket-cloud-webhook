package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repoupdated;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCloudWebhookRepoUpdatedChangesLanguageBuilder {

    private String newValue;
    private String old;

    private BitbucketCloudWebhookRepoUpdatedChangesLanguageBuilder() {}

    public static BitbucketCloudWebhookRepoUpdatedChangesLanguageBuilder builder() {
        return new BitbucketCloudWebhookRepoUpdatedChangesLanguageBuilder();
    }

    public static BitbucketCloudWebhookRepoUpdatedChangesLanguageBuilder builder(final BitbucketCloudWebhookRepoUpdatedChangesLanguage from) {
        return new BitbucketCloudWebhookRepoUpdatedChangesLanguageBuilder()
                .newValue(from.newValue())
                .old(from.old());
    }

    public BitbucketCloudWebhookRepoUpdatedChangesLanguageBuilder newValue(final String newValue) {
        this.newValue = newValue;
        return this;
    }

    public BitbucketCloudWebhookRepoUpdatedChangesLanguageBuilder old(final String old) {
        this.old = old;
        return this;
    }

    public BitbucketCloudWebhookRepoUpdatedChangesLanguage build() {
        return new BitbucketCloudWebhookRepoUpdatedChangesLanguage(newValue, old);
    }
}
