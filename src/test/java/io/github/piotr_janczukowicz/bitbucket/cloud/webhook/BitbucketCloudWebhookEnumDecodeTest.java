package io.github.piotr_janczukowicz.bitbucket.cloud.webhook;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookBranchMergeStrategy;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookCommitCommentContentMarkup;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookCommitSummaryMarkup;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookCommitstatusState;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookIssueCommentContentMarkup;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookIssuePriority;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookIssueState;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookIssueType;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookParticipantRole;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookParticipantState;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequestCommentContentMarkup;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequestEndpointBranchMergeStrategy;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequestRenderedDescriptionMarkup;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequestRenderedReasonMarkup;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequestRenderedTitleMarkup;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequestState;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequestSummaryMarkup;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepositoryForkPolicy;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepositoryScm;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookSnippetCommitSummaryMarkup;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookSnippetScm;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repotransfer.BitbucketCloudWebhookWorkspaceForkingMode;
import java.nio.charset.StandardCharsets;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class BitbucketCloudWebhookEnumDecodeTest extends BaseMappingTest {

    private static Stream<Arguments> openEnums() {
        return Stream.of(
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookBranchMergeStrategy",
                        BitbucketCloudWebhookBranchMergeStrategy.class,
                        "\"__unknown__\"",
                        BitbucketCloudWebhookBranchMergeStrategy.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookCommitCommentContentMarkup",
                        BitbucketCloudWebhookCommitCommentContentMarkup.class,
                        "\"__unknown__\"",
                        BitbucketCloudWebhookCommitCommentContentMarkup.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookCommitSummaryMarkup",
                        BitbucketCloudWebhookCommitSummaryMarkup.class,
                        "\"__unknown__\"",
                        BitbucketCloudWebhookCommitSummaryMarkup.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookCommitstatusState",
                        BitbucketCloudWebhookCommitstatusState.class,
                        "\"__unknown__\"",
                        BitbucketCloudWebhookCommitstatusState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookIssueCommentContentMarkup",
                        BitbucketCloudWebhookIssueCommentContentMarkup.class,
                        "\"__unknown__\"",
                        BitbucketCloudWebhookIssueCommentContentMarkup.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookIssuePriority",
                        BitbucketCloudWebhookIssuePriority.class,
                        "\"__unknown__\"",
                        BitbucketCloudWebhookIssuePriority.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookIssueState",
                        BitbucketCloudWebhookIssueState.class,
                        "\"__unknown__\"",
                        BitbucketCloudWebhookIssueState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookIssueType",
                        BitbucketCloudWebhookIssueType.class,
                        "\"__unknown__\"",
                        BitbucketCloudWebhookIssueType.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookParticipantRole",
                        BitbucketCloudWebhookParticipantRole.class,
                        "\"__unknown__\"",
                        BitbucketCloudWebhookParticipantRole.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookParticipantState",
                        BitbucketCloudWebhookParticipantState.class,
                        "\"__unknown__\"",
                        BitbucketCloudWebhookParticipantState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequestCommentContentMarkup",
                        BitbucketCloudWebhookPullrequestCommentContentMarkup.class,
                        "\"__unknown__\"",
                        BitbucketCloudWebhookPullrequestCommentContentMarkup.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequestEndpointBranchMergeStrategy",
                        BitbucketCloudWebhookPullrequestEndpointBranchMergeStrategy.class,
                        "\"__unknown__\"",
                        BitbucketCloudWebhookPullrequestEndpointBranchMergeStrategy.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequestRenderedDescriptionMarkup",
                        BitbucketCloudWebhookPullrequestRenderedDescriptionMarkup.class,
                        "\"__unknown__\"",
                        BitbucketCloudWebhookPullrequestRenderedDescriptionMarkup.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequestRenderedReasonMarkup",
                        BitbucketCloudWebhookPullrequestRenderedReasonMarkup.class,
                        "\"__unknown__\"",
                        BitbucketCloudWebhookPullrequestRenderedReasonMarkup.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequestRenderedTitleMarkup",
                        BitbucketCloudWebhookPullrequestRenderedTitleMarkup.class,
                        "\"__unknown__\"",
                        BitbucketCloudWebhookPullrequestRenderedTitleMarkup.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequestState",
                        BitbucketCloudWebhookPullrequestState.class,
                        "\"__unknown__\"",
                        BitbucketCloudWebhookPullrequestState.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookPullrequestSummaryMarkup",
                        BitbucketCloudWebhookPullrequestSummaryMarkup.class,
                        "\"__unknown__\"",
                        BitbucketCloudWebhookPullrequestSummaryMarkup.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepositoryForkPolicy",
                        BitbucketCloudWebhookRepositoryForkPolicy.class,
                        "\"__unknown__\"",
                        BitbucketCloudWebhookRepositoryForkPolicy.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookRepositoryScm",
                        BitbucketCloudWebhookRepositoryScm.class,
                        "\"__unknown__\"",
                        BitbucketCloudWebhookRepositoryScm.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookSnippetCommitSummaryMarkup",
                        BitbucketCloudWebhookSnippetCommitSummaryMarkup.class,
                        "\"__unknown__\"",
                        BitbucketCloudWebhookSnippetCommitSummaryMarkup.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common.BitbucketCloudWebhookSnippetScm",
                        BitbucketCloudWebhookSnippetScm.class,
                        "\"__unknown__\"",
                        BitbucketCloudWebhookSnippetScm.UNRECOGNIZED),
                Arguments.of(
                        "io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repotransfer.BitbucketCloudWebhookWorkspaceForkingMode",
                        BitbucketCloudWebhookWorkspaceForkingMode.class,
                        "\"__unknown__\"",
                        BitbucketCloudWebhookWorkspaceForkingMode.UNRECOGNIZED));
    }

    @MethodSource("openEnums")
    @ParameterizedTest(name = "{0}")
    void decode_shouldReturnUnrecognized_whenTheValueIsUnknown(
            final String name, final Class<?> type, final String json, final Object unrecognized) {
        final Object decoded = codec().decode(json.getBytes(StandardCharsets.UTF_8), type);

        assertThat(decoded).isEqualTo(unrecognized);
    }
}
