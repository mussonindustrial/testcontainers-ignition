package com.mussonindustrial.testcontainers.ignition.internal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class ContainerPlanTest {

    @Test
    void placesRuntimeArgumentsBeforeSeparatorRegardlessOfInsertionOrder() {
        ContainerPlan plan = ContainerPlan.builder()
                .supplementalArguments("-Dignition.allowunsignedmodules=true")
                .runtimeArguments("-m", "2048")
                .supplementalArguments("gateway.resolveHostNames=true")
                .runtimeArguments("-d")
                .build();

        assertEquals(
                List.of(
                        "-m",
                        "2048",
                        "-d",
                        "--",
                        "-Dignition.allowunsignedmodules=true",
                        "gateway.resolveHostNames=true"),
                plan.arguments());
    }

    @Test
    void omitsSeparatorWithoutSupplementalArguments() {
        ContainerPlan plan =
                ContainerPlan.builder().runtimeArguments("-m", "2048").build();

        assertEquals(List.of("-m", "2048"), plan.arguments());
    }
}
