package com.soccman.operations.infrastructure.messaging;

import com.soccman.operations.application.FindMostOverdueTaskUseCase;
import io.eventuate.tram.messaging.producer.MessageProducer;
import io.eventuate.tram.messaging.producer.MessageBuilder;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Profile("tram")
public class TaskEscalationMessaging {
    private final FindMostOverdueTaskUseCase tasks;
    private final MessageProducer producer;
    private final org.springframework.jdbc.core.JdbcTemplate jdbc;
    private final com.fasterxml.jackson.databind.ObjectMapper json;

    public TaskEscalationMessaging(FindMostOverdueTaskUseCase tasks, MessageProducer producer,
            org.springframework.jdbc.core.JdbcTemplate jdbc, com.fasterxml.jackson.databind.ObjectMapper json) {
        this.tasks = tasks;
        this.producer = producer;
        this.jdbc = jdbc;
        this.json = json;
    }

    @Transactional
    public boolean escalate(long threshold) {
        if (threshold < 0) throw new IllegalArgumentException("Negative threshold");
        var task = tasks.execute(threshold).filter(t -> t.daysBeyondEscalationThreshold() > 0);
        if (task.isEmpty()) return false;
        var t = task.get();
        int inserted = jdbc.update("insert into task_escalation(order_code, task_name, overdue_days) values (?, ?, ?) on conflict do nothing",
                t.orderCode(), t.taskName(), t.overdueDays());
        if (inserted == 0) return false;
        try {
            producer.send("task-escalated", MessageBuilder.withPayload(json.writeValueAsString(t)).build());
        } catch (com.fasterxml.jackson.core.JsonProcessingException e) {
            throw new IllegalStateException(e);
        }
        return true;
    }
}
