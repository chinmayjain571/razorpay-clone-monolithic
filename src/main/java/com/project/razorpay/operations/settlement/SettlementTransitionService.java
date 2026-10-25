package com.project.razorpay.operations.settlement;

import com.project.razorpay.common.enums.SettlementActor;
import com.project.razorpay.common.enums.SettlementEvent;
import com.project.razorpay.common.enums.SettlementStatus;
import com.project.razorpay.operations.entity.Settlement;
import com.project.razorpay.operations.entity.SettlementTransitionLog;
import com.project.razorpay.operations.repository.SettlementTransitionLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class SettlementTransitionService {

    private final SettlementStateMachine settlementStateMachine;
    private final SettlementTransitionLogRepository settlementTransitionLogRepository;

    public SettlementStatus apply(
            Settlement settlement,
            SettlementEvent event,
            SettlementActor actor
    ) {
        SettlementStatus current = settlement.getStatus();
        SettlementStatus next = settlementStateMachine.transition(current, event);

        SettlementTransitionLog transitionLog = SettlementTransitionLog.builder()
                .settlement(settlement)
                .fromStatus(current)
                .event(event)
                .toStatus(next)
                .actor(actor)
                .occurredAt(LocalDateTime.now())
                .build();

        settlement.setStatus(next);
        settlementTransitionLogRepository.save(transitionLog);
        return next;
    }
}
