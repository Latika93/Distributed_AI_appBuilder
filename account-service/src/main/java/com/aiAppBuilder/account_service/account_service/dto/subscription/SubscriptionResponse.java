package com.aiAppBuilder.account_service.account_service.dto.subscription;

import com.aiAppBuilder.common_lib.common_lib.dto.PlanDto;

import java.time.Instant;

public record SubscriptionResponse(
        PlanDto plan,
        String status,
        Instant currentPeriodEnd,
        Long tokensUsedThisCycle
) {
}
