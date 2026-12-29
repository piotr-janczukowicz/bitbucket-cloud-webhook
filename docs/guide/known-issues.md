# Known issues

Places where the published API description is wrong or ambiguous, and what this library does about each. Every item names the Java types it affects. A response that does not decode, or a value that surprises you and is not listed here, is worth an issue.

## `common`

- **Where:** `BitbucketCloudWebhookBranch` (`type`)
  - **The API description:** A branch is described as requiring its type, while a delivery can carry the main branch of a new fork as an empty object.
  - **This library:** The type of a branch is optional.
  - **You see:** The type of a branch can be null, as can every other value of the main branch of a fork that has no branch yet.

- **Where:** `BitbucketCloudWebhookCommentResolution` (`type`)
  - **The API description:** A comment resolution is described as requiring its type, while a delivery can carry the resolution as an empty object.
  - **This library:** The type of a comment resolution is optional.
  - **You see:** The type of a comment resolution can be null.

- **Where:** `BitbucketCloudWebhookCommitCommentContent` (`type`), `BitbucketCloudWebhookPullrequestCommentContent` (`type`), `BitbucketCloudWebhookPullrequestRenderedDescription` (`type`), `BitbucketCloudWebhookPullrequestRenderedTitle` (`type`), `BitbucketCloudWebhookPullrequestSummary` (`type`)
  - **The API description:** The rendered texts of pull requests and of pull request and commit comments are described with their raw text, markup and HTML only, while the deliveries also carry a type.
  - **This library:** These rendered texts have a type component, which reads `rendered`.
  - **You see:** Read the type of a rendered text from its component.

- **Where:** `BitbucketCloudWebhookIssueCommentContent` (`type`)
  - **The API description:** The content of an issue comment is described like that of every comment, without a type.
  - **This library:** The content of an issue comment takes the type component from the comment schema it shares with pull request and commit comments.
  - **You see:** Read the type of an issue comment's content from its component, as for the other comments.

- **Where:** `BitbucketCloudWebhookProjectLinks` (`self`)
  - **The API description:** The links of a project are described without the self link, which the deliveries carry.
  - **This library:** The links of a project have the self link as a component.
  - **You see:** Read the self link of a project from its component.

- **Where:** `BitbucketCloudWebhookPullrequestEndpointBranch` (`sync_strategies`)
  - **The API description:** The branch of a pull request's source or destination is described without sync strategies, which the deliveries carry for the source branch.
  - **This library:** The branch has the sync strategies as a list of texts.
  - **You see:** Read the sync strategies of a source branch from their component; it is null where a delivery sends none.

- **Where:** `BitbucketCloudWebhookPullrequestEndpointCommit` (`links`, `type`), `BitbucketCloudWebhookPullrequestMergeCommit` (`links`, `type`)
  - **The API description:** The commits of a pull request's source, destination and merge are described with their hash only, while the deliveries also carry a type and links.
  - **This library:** These commits have the type and the self and HTML links as components.
  - **You see:** Read the type and the links of these commits from their components.

- **Where:** `BitbucketCloudWebhookPullrequestLinks` (`request-changes`, `statuses`)
  - **The API description:** The links of a pull request are described without the request-changes and statuses links, which the deliveries carry.
  - **This library:** The links of a pull request have the request-changes and statuses links as components.
  - **You see:** Read both links from their components.

- **Where:** `BitbucketCloudWebhookRepositoryLinks` (`branches`, `source`, `tags`)
  - **The API description:** The links of a repository are described without the branches, source and tags links, which the deliveries carry.
  - **This library:** The links of a repository have the branches, source and tags links as components.
  - **You see:** Read these links of a repository from their components.
