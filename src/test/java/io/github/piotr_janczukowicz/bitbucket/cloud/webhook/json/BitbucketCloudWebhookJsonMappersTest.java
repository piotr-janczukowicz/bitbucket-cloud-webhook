package io.github.piotr_janczukowicz.bitbucket.cloud.webhook.json;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.lang.reflect.Constructor;
import java.time.Instant;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.exc.MismatchedInputException;

@UnitTest
class BitbucketCloudWebhookJsonMappersTest {

    record Time(Instant instant) {}

    @Test
    void defaults_shouldReadATime_whenItHasAnOffset() {
        final String json = "{\"instant\":\"2015-04-06T17:34:59.195330+01:00\"}";

        final Time time = BitbucketCloudWebhookJsonMappers.defaults().readValue(json, Time.class);

        assertThat(time.instant()).isEqualTo(Instant.parse("2015-04-06T16:34:59.195330Z"));
    }

    @Test
    void defaults_shouldRefuse_whenATextIsNoTime() {
        final Throwable thrown = catchThrowable(
                () -> BitbucketCloudWebhookJsonMappers.defaults().readValue("{\"instant\":\"yesterday\"}", Time.class));

        assertThat(thrown).isInstanceOf(MismatchedInputException.class);
    }

    @Test
    void defaults_shouldReturnTheSameMapper_whenCalledTwice() {
        assertThat(BitbucketCloudWebhookJsonMappers.defaults()).isSameAs(BitbucketCloudWebhookJsonMappers.defaults());
    }

    @Test
    void constructor_shouldRefuse_whenCalledByReflection() throws ReflectiveOperationException {
        final Constructor<BitbucketCloudWebhookJsonMappers> constructor =
                BitbucketCloudWebhookJsonMappers.class.getDeclaredConstructor();
        constructor.setAccessible(true);

        final Throwable thrown = catchThrowable(constructor::newInstance);

        assertThat(thrown).hasCauseInstanceOf(UnsupportedOperationException.class);
    }
}
