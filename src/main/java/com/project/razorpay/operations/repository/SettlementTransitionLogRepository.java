package com.project.razorpay.operations.repository;

import com.project.razorpay.operations.entity.SettlementTransitionLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SettlementTransitionLogRepository extends JpaRepository<SettlementTransitionLog, UUID> {
}
