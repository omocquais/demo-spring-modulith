package com.om.demospringmodulith.supports.adapters.in;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SupportController {

    @GetMapping("/support")
    SupportDTO support(SupportRequest supportRequest) {
        return new SupportDTO(1, "support");
    }
}
