package io.github.piotr_janczukowicz.bitbucket.cloud.webhook;

import io.github.piotr_janczukowicz.json.JsonCodec;
import io.github.piotr_janczukowicz.json.testsupport.AbstractMappingTest;

public abstract class BaseMappingTest extends AbstractMappingTest {

    @Override
    protected JsonCodec codec() {
        return TestJsonCodec.INSTANCE;
    }
}
