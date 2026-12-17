package com.mussonindustrial.testcontainers.ignition;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import com.mussonindustrial.testcontainers.IgnitionTestImage;
import org.junit.jupiter.api.Test;

class IgnitionContainerCommandTest {

    @Test
    void placesMaxMemoryBeforeUnsignedModulesSeparator() {
        try (CapturingIgnitionContainer container =
                new CapturingIgnitionContainer(IgnitionTestImage.IGNITION_8_3_8.getDockerImageName())) {

            container.withAllowUnsignedModules().withMaxMemory("2048");
            container.applyConfiguration();

            assertArrayEquals(
                    new String[] {"-m", "2048", "--", "-Dignition.allowunsignedmodules=true"},
                    container.getCommandParts());
        }
    }
}
