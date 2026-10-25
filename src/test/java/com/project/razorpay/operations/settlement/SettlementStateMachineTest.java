package com.project.razorpay.operations.settlement;

import com.project.razorpay.common.enums.SettlementEvent;
import com.project.razorpay.common.enums.SettlementStatus;
import com.project.razorpay.common.exception.InvalidStateTransitionException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SettlementStateMachineTest {

    private final SettlementStateMachine stateMachine = new SettlementStateMachine();

    @Test
    void movesSettlementThroughSuccessfulTransferLifecycle() {
        SettlementStatus initiated = stateMachine.transition(
                SettlementStatus.CREATED,
                SettlementEvent.INITIATE
        );
        SettlementStatus pending = stateMachine.transition(
                initiated,
                SettlementEvent.ACCEPT
        );
        SettlementStatus processed = stateMachine.transition(
                pending,
                SettlementEvent.COMPLETE
        );

        assertEquals(SettlementStatus.INITIATED, initiated);
        assertEquals(SettlementStatus.PENDING, pending);
        assertEquals(SettlementStatus.PROCESSED, processed);
    }

    @Test
    void marksPendingSettlementFailedWhenBankRejectsTransfer() {
        SettlementStatus status = stateMachine.transition(
                SettlementStatus.PENDING,
                SettlementEvent.FAIL
        );

        assertEquals(SettlementStatus.FAILED, status);
    }

    @Test
    void doesNotAllowProcessingBeforeTransferIsPending() {
        assertThrows(
                InvalidStateTransitionException.class,
                () -> stateMachine.transition(
                        SettlementStatus.CREATED,
                        SettlementEvent.COMPLETE
                )
        );
    }
}
