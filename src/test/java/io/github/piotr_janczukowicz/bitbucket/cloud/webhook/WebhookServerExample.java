package io.github.piotr_janczukowicz.bitbucket.cloud.webhook;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import io.github.piotr_janczukowicz.bitbucket.cloud.webhook.repopush.BitbucketCloudWebhookRepoPushEvent;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.function.Consumer;

public final class WebhookServerExample {

    private static final String PATH = "/bitbucket/webhook";
    private static final int DEFAULT_PORT = 8080;

    private WebhookServerExample() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static HttpServer start(final int port, final String secret, final Consumer<String> out) throws IOException {
        final BitbucketCloudWebhookReceiver receiver = BitbucketCloudWebhookReceiver.of(secret);
        final HttpServer server = HttpServer.create(new InetSocketAddress(InetAddress.getLoopbackAddress(), port), 0);
        server.createContext(PATH, exchange -> handle(exchange, receiver, out));
        server.start();
        return server;
    }

    private static void handle(
            final HttpExchange exchange, final BitbucketCloudWebhookReceiver receiver, final Consumer<String> out)
            throws IOException {
        try (exchange) {
            if (!"POST".equals(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(405, -1);
                return;
            }
            final byte[] body = exchange.getRequestBody().readNBytes(BitbucketCloudWebhookReceiver.MAX_BODY_BYTES + 1);
            exchange.sendResponseHeaders(answer(exchange, receiver, body, out), -1);
        }
    }

    private static int answer(
            final HttpExchange exchange,
            final BitbucketCloudWebhookReceiver receiver,
            final byte[] body,
            final Consumer<String> out) {
        try {
            final BitbucketCloudWebhookEvent event = receiver.receive(exchange.getRequestHeaders()::getFirst, body);
            out.accept(describe(event));
            return 200;
        } catch (BitbucketCloudWebhookAuthenticationException e) {
            return 401;
        } catch (BitbucketCloudWebhookDecodeException e) {
            return 400;
        } catch (RuntimeException e) {
            return 500;
        }
    }

    static String describe(final BitbucketCloudWebhookEvent event) {
        return switch (event) {
            case BitbucketCloudWebhookRepoPushEvent push ->
                "push to " + push.repository().fullName();
            case BitbucketCloudWebhookUnknownEvent unknown -> "unknown event " + unknown.eventName();
            default -> event.getClass().getSimpleName();
        };
    }

    @SuppressWarnings("PMD.SystemPrintln")
    public static void main(final String[] args) throws IOException {
        final String secret = System.getenv("WEBHOOK_SECRET");
        if (secret == null || secret.isBlank()) {
            System.err.println("Set WEBHOOK_SECRET to the secret of the webhook.");
            return;
        }
        final int port = args.length > 0 ? Integer.parseInt(args[0]) : DEFAULT_PORT;
        final HttpServer server = start(port, secret, System.out::println);
        System.out.println(
                "Listening on http://127.0.0.1:" + server.getAddress().getPort() + PATH);
    }
}
