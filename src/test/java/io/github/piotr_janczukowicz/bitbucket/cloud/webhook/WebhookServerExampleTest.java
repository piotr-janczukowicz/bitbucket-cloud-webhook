package io.github.piotr_janczukowicz.bitbucket.cloud.webhook;

import static org.assertj.core.api.Assertions.assertThat;

import com.sun.net.httpserver.HttpServer;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import io.github.piotr_janczukowicz.webhook.testsupport.AbstractWebhookServerExampleTest;
import java.io.IOException;
import java.util.Map;
import java.util.function.Consumer;
import org.junit.jupiter.api.Test;

@UnitTest
class WebhookServerExampleTest extends AbstractWebhookServerExampleTest {

    private static final String SECRET = "It's a Secret to Everybody";

    @Override
    protected HttpServer start(final Consumer<String> out) throws IOException {
        return WebhookServerExample.start(0, SECRET, out);
    }

    @Override
    protected String path() {
        return "/bitbucket/webhook";
    }

    @Override
    protected Map<String, String> headers(final String event, final byte[] body) {
        return Map.of(
                "X-Event-Key",
                event,
                signatureHeader(),
                BitbucketCloudWebhookVerifier.of(SECRET).sign(body));
    }

    @Override
    protected String signatureHeader() {
        return "X-Hub-Signature";
    }

    @Override
    protected String pushEvent() {
        return "repo:push";
    }

    @Override
    protected byte[] pushBody() {
        return fixture("repopush/webhook-repo-push-event.json");
    }

    @Override
    protected String selectedEvent() {
        return "pullrequest:created";
    }

    @Override
    protected byte[] selectedBody() {
        return fixture("pullrequestcreated/webhook-pullrequest-created-event.json");
    }

    @Override
    protected String selectedLine() {
        return "BitbucketCloudWebhookPullrequestCreatedEvent";
    }

    private static byte[] fixture(final String name) {
        return FileUtils.readBytes(WebhookServerExampleTest.class, name);
    }

    @Test
    void post_shouldAnswer500_whenTheHandlerFails() throws Exception {
        final int status = postPushWhileTheHandlerFails();

        assertThat(status).isEqualTo(500);
    }
}
