package pagebuilder;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertSame;

class BuildPageContextTest {
    @Test
    void appliesTheSelectedStrategyToTheProvidedObject() {
        Object value = new Object();
        Object[] received = new Object[1];
        BuildPageContext context = new BuildPageContext();
        context.setBuildPageStrategy(input -> received[0] = input);

        context.applyBuildPageStrategy(value);

        assertSame(value, received[0]);
    }
}
