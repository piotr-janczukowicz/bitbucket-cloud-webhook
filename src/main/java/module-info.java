module io.github.piotr_janczukowicz.bitbucketcloudwebhook {
    requires common.webhook;
    requires transitive tools.jackson.databind;
    requires org.slf4j;
    requires org.jspecify;
    requires static java.compiler;
    requires static jdk.httpserver; // the example endpoint is the only user

    exports io.github.piotr_janczukowicz.bitbucket.cloud.webhook;

    // generated:exports begin
    exports io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.webhook.issuecommentcreated;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.webhook.issuecreated;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.webhook.issueupdated;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pipelinespancreated;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.webhook.projectupdated;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestapproved;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestchangesrequestcreated;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestchangesrequestremoved;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcommentcreated;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcommentdeleted;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcommentreopened;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcommentresolved;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcommentupdated;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcreated;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestfulfilled;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestpush;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestrejected;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestunapproved;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestupdated;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repocommitcommentcreated;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repocommitstatuscreated;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repocommitstatusupdated;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repocreated;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repodeleted;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repofork;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repoimported;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repotransfer;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repoupdated;

    opens io.github.piotr_janczukowicz.bitbucket.cloud.webhook.common to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.webhook.issuecommentcreated to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.webhook.issuecreated to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.webhook.issueupdated to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pipelinespancreated to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.webhook.projectupdated to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestapproved to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestchangesrequestcreated to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestchangesrequestremoved to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcommentcreated to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcommentdeleted to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcommentreopened to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcommentresolved to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcommentupdated to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestcreated to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestfulfilled to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestpush to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestrejected to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestunapproved to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.webhook.pullrequestupdated to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repocommitcommentcreated to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repocommitstatuscreated to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repocommitstatusupdated to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repocreated to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repodeleted to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repofork to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repoimported to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repotransfer to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repoupdated to
            tools.jackson.databind,
            common.util;
// generated:exports end
}
