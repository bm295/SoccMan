package com.soccman.operations.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TaskEscalationPolicyTest {

    private final TaskEscalationPolicy policy = new TaskEscalationPolicy();

    @ParameterizedTest
    @CsvSource({
            "3, 5, 0",
            "5, 5, 0",
            "7, 5, 2",
            "7, 0, 7",
            "0, 5, 0",
            "-2, 5, 0",
            "9223372036854775807, 0, 9223372036854775807",
            "-9223372036854775808, 1, 0"
    })
    void calculatesThresholdExcessDirectly(long overdueDays, long thresholdDays, long expected) {
        assertEquals(expected, policy.daysBeyondEscalationThreshold(overdueDays, thresholdDays));
    }

    @Test
    void directCalculationRejectsNegativeThreshold() {
        assertThrows(IllegalArgumentException.class,
                () -> policy.daysBeyondEscalationThreshold(3, -1));
    }

    @Test
    void findsMostOverdueIncompleteTaskAndCalculatesThresholdExcess() {
        var tasks = List.of(
                new OperationTask("SO-001", "Call customer", true, 7),
                new OperationTask("SO-001", "Prepare package", false, 3),
                new OperationTask("SO-001", "Confirm delivery", false, 1)
        );

        MostOverdueTask result = policy.findMostOverdue(tasks, 1).orElseThrow();

        assertEquals("Prepare package", result.taskName());
        assertEquals(3, result.overdueDays());
        assertEquals(2, result.daysBeyondEscalationThreshold());
    }

    @Test
    void returnsEmptyWhenThereAreNoIncompleteOverdueTasks() {
        var tasks = List.of(
                new OperationTask("SO-001", "Completed late task", true, 5),
                new OperationTask("SO-002", "Upcoming task", false, 0)
        );

        assertTrue(policy.findMostOverdue(tasks, 1).isEmpty());
    }

    @Test
    void rejectsNegativeEscalationThreshold() {
        assertThrows(
                IllegalArgumentException.class,
                () -> policy.findMostOverdue(List.of(), -1)
        );
    }
}
