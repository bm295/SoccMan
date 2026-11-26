package com.soccman.operations.infrastructure.messaging;

import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.*;

@RestController
@Profile("tram")
@RequestMapping("/api/operations/escalations")
public class EscalationController {
    private final TaskEscalationMessaging messaging;
    public EscalationController(TaskEscalationMessaging messaging) { this.messaging = messaging; }
    @PostMapping
    public boolean escalate(@RequestParam(defaultValue="1") long threshold) {
        return messaging.escalate(threshold);
    }
}
