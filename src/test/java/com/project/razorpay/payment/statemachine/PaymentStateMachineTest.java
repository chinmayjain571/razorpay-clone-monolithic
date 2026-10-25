package com.project.razorpay.payment.statemachine;

import com.project.razorpay.common.enums.PaymentEvent;
import com.project.razorpay.common.enums.PaymentStatus;
import com.project.razorpay.common.exception.InvalidStateTransitionException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PaymentStateMachineTest {

    private final PaymentStateMachine stateMachine = new PaymentStateMachine();

    @Test
    void movesPaymentThroughCaptureLifecycle() {
        PaymentStatus capturing = stateMachine.transition(
                PaymentStatus.AUTHORIZED,
                PaymentEvent.CAPTURE_REQUEST
        );
        PaymentStatus captured = stateMachine.transition(
                capturing,
                PaymentEvent.CAPTURE_SUCCESS
        );

        assertEquals(PaymentStatus.CAPTURING, capturing);
        assertEquals(PaymentStatus.CAPTURED, captured);
    }

    @Test
    void keepsSettlementEventsOutOfPaymentStateMachine() {
        assertThrows(
                InvalidStateTransitionException.class,
                () -> stateMachine.transition(PaymentStatus.CAPTURED, PaymentEvent.CAPTURE_SUCCESS)
        );
    }
}
