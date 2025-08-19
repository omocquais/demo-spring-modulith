package com.om.demospringmodulith.legacy.infrastructure.adapters.in;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LegacyController {

    @GetMapping ("/legacy")
    LegacySupportDTO  legacySupport() {
        return new LegacySupportDTO(12, "legacySupport");
    }
}
