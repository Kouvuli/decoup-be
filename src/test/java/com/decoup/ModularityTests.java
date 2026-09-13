package com.decoup;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

import static org.assertj.core.api.Assertions.assertThat;

class ModularityTests {

    private final ApplicationModules modules = ApplicationModules.of(DecoUpApplication.class);

    @Test
    void discoversEveryDeclaredDomain() {
        assertThat(modules.stream().map(module -> module.getIdentifier().toString()))
                .containsExactlyInAnyOrder(
                        "identity", "marketplace", "order", "booking", "payment",
                        "shipping", "chat", "notification", "media", "search");
    }

    @Test
    void verifiesDomainBoundaries() {
        modules.verify();
    }
}
